import { createApp } from 'vue'
import './style.css'
import App from './App.vue'

if (import.meta.env.DEV) {
    const quarkusDevWs = new WebSocket('ws://localhost:8080/quarkus/live-reload')

    quarkusDevWs.onmessage = (event) => {
        // When Quarkus re-compiles and sends an update notification event
        if (event.data === 'reload') {
            console.log('🔄 Quarkus backend changed. Refreshing metadata pipeline...')
            window.location.reload()
        }
    }
}
createApp(App).mount('#app')
