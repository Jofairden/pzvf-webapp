import {defineConfig} from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'path'
import { fileURLToPath } from 'url'

const __dirname = path.dirname(fileURLToPath(import.meta.url))

// https://vite.dev/config/
export default defineConfig({
    plugins: [
        vue(),
        {
            name: 'quarkus-watch-plugin',
            configureServer(server) {
                const backendPath = path.resolve(__dirname, '../backend/src/main/kotlin')

                console.log(`📡 [Vite Plugin] Actively tracking directory path: ${backendPath}`)
                server.watcher.add(backendPath)

                server.watcher.on('change', (filePath) => {
                    if (filePath.endsWith('.kt')) {
                        console.log(`\n⚡ Backend code altered: ${path.basename(filePath)}. Pushing HMR broadcast...`)

                        server.ws.send({
                            type: 'custom',
                            event: 'backend-api-updated'
                        })
                    }
                })
            }
        }
    ],
    // send vite build output to quarkus path
    // quarkus will watch and hot-reload in dev mode
    build: {
        outDir: '../backend/src/main/resources/META-INF/resources',
        emptyOutDir: false
    },
    server: {
        strictPort: true,
        port: 5173,
        // add quarkus as an /api proxy
        proxy: {
            '/api': {
                target: 'http://localhost:8080',
                changeOrigin: true
            }
        },
        // CRITICAL: Force Vite to allow file watching outside the /frontend subfolder boundary
        fs: {
            allow: [
                __dirname,
                path.resolve(__dirname, '../backend')
            ]
        },
        forwardConsole: {
            unhandledErrors: true,
            logLevels: ['warn', 'error'],
        },
    }
})
