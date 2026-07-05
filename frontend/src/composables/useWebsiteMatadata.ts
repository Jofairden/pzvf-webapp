import { ref, watch } from 'vue'

export function useWebsiteMetadata() {
    const DEFAULT_TITLE = 'Postzegelveiling Friesland'
    const websiteTitle = ref(DEFAULT_TITLE)

    /**
     * Updates or creates any meta tag dynamically.
     * Supports standard tags (name) and Open Graph tags (property).
     */
    const updateMetaTag = (attributeType: 'name' | 'property', key: string, content: string) => {
        if (!content) return
        const element = document.querySelector(`meta[${attributeType}="${key}"]`) as HTMLMetaElement | null
        if (element) {
            element.content = content
        } else {
            const meta = document.createElement('meta')
            meta.setAttribute(attributeType, key)
            meta.content = content
            document.head.appendChild(meta)
        }
    }

    const fetchMetadata = async () => {
        try {
            const response = await fetch('/api/site/metadata')
            if (!response.ok) throw new Error(`HTTP error! Status: ${response.status}`)

            const data = await response.json()

            // Extract values with default fallbacks
            const title = data.title || DEFAULT_TITLE
            const description = data.description || 'Default Description'
            const keywordsArray = data.keywords || []

            // Sync reactive ref state
            websiteTitle.value = title

            // Update native DOM elements
            updateMetaTag('name', 'description', description)
            updateMetaTag('name', 'keywords', keywordsArray.join(', '))

            // Update Open Graph Social Tags
            updateMetaTag('property', 'og:title', title)
            updateMetaTag('property', 'og:description', description)
        } catch (error) {
            console.error('Failed to fetch website metadata:', error)
            websiteTitle.value = DEFAULT_TITLE
        }
    }

    // Synchronize document title with the reactive ref changes automatically
    watch(websiteTitle, (newTitle) => {
        const finalTitle = newTitle || DEFAULT_TITLE
        document.title = finalTitle
        updateMetaTag('property', 'og:title', finalTitle)
    }, { immediate: true })

    return {
        websiteTitle,
        fetchMetadata
    }
}