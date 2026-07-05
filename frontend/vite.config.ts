import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// https://vite.dev/config/
export default defineConfig({
  plugins: [vue()],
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
    forwardConsole: {
      unhandledErrors: true,
      logLevels: ['warn', 'error'],
    },
  }
})
