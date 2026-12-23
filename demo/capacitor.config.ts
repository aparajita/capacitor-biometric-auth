// / <reference types="@capacitor/splash-screen" />

import type { CapacitorConfig } from '@capacitor/cli'
import { KeyboardResize } from '@capacitor/keyboard'

const config: CapacitorConfig = {
  appId: 'com.aparajita.capacitor.biometricauthdemo',
  appName: 'Biometry',
  loggingBehavior: 'debug',
  server: {
    androidScheme: 'http',
    errorPath: 'error.html',
  },
  android: {
    // Matches cssTarget in vite.config.mjs. A WebView older than this shows errorPath.
    minWebViewVersion: 89,
  },
  webDir: 'dist',
  plugins: {
    Keyboard: {
      resize: KeyboardResize.None,
    },
    SplashScreen: {
      launchAutoHide: false,
    },
  },
}

export default config
