import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'com.workonnection.app',
  appName: 'Workonnection',
  webDir: 'dist',
  server: {
    androidScheme: 'https'
  }
};

export default config;
