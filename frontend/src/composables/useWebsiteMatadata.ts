import { ref, watch, computed } from 'vue'

interface CustomMetadata {
    title?: string
    description?: string
    keywords?: string[]
    image?: string
}

const DEFAULT_TITLE = 'Postzegelveiling Friesland'

export function useWebsiteMetadata() {
    const apiData = ref<CustomMetadata>({})
    const overrideData = ref<CustomMetadata | null>(null)

    const activeTitle = computed(() => overrideData.value?.title || apiData.value.title || DEFAULT_TITLE)
    const activeDescription = computed(() => overrideData.value?.description || apiData.value.description || '')
    const activeKeywords = computed(() => (overrideData.value?.keywords || apiData.value.keywords || []).join(', '))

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
            apiData.value = await response.json()
        } catch (error) {
            console.error('Failed to fetch website metadata:', error)
        }
    }

    const setOverrideMetadata = (data: CustomMetadata) => { overrideData.value = data }
    const clearOverrideMetadata = () => { overrideData.value = null }

    watch([activeTitle, activeDescription, activeKeywords], () => {
        document.title = activeTitle.value
        updateMetaTag('name', 'description', activeDescription.value)
        updateMetaTag('name', 'keywords', activeKeywords.value)
        updateMetaTag('property', 'og:title', activeTitle.value)
        updateMetaTag('property', 'og:description', activeDescription.value)
    }, { immediate: true })

    // -------------------------------------------------------------
    // VITE HOT RELOAD BRIDGE
    // -------------------------------------------------------------
    if (import.meta.hot) {
        import.meta.hot.on('backend-api-updated', () => {
            // Small buffer allows Quarkus Dev mode to compile and hot-swap the Java classes
            setTimeout(async () => {
                console.log('🔄 Re-fetching metadata from freshly compiled Quarkus endpoint...')
                await fetchMetadata()
            }, 2500)
        })
    }

    return {
        websiteTitle: activeTitle,
        fetchMetadata,
        setOverrideMetadata,
        clearOverrideMetadata
    }
}