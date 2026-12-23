import { fileURLToPath, URL } from 'node:url'

import vue from '@vitejs/plugin-vue'
import { defineConfig } from 'vite'

export default defineConfig({
  build: {
    chunkSizeWarningLimit: 1000,
    outDir: fileURLToPath(new URL('dist', import.meta.url)),
    emptyOutDir: true,
    sourcemap: process.env.NODE_ENV !== 'production',
    minify: process.env.NODE_ENV === 'production',
    target: 'es2017',
    // The oldest browsers to support. Without them the CSS minifier rewrites logical
    // properties as :lang() selectors, which follow language, not direction
    cssTarget: ['chrome89', 'ios16', 'safari16'],
    // @ionic/core marks its components side-effect free only in
    // components/package.json, which is not applied here; without this hint
    // every Ionic component is bundled
    rolldownOptions: {
      treeshake: {
        moduleSideEffects: [
          { test: /\/@ionic\/core\/components\//u, sideEffects: false },
        ],
      },
    },
  },
  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('src', import.meta.url)),
    },
  },
  server: {
    watch: {
      ignored: [
        '**/node_modules/**',
        '**/dist/**',
        '**/.git/**',
        '**/ios/**',
        '**/android/**',
      ],
    },
  },
})
