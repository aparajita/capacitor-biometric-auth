import { createRouter, createWebHistory } from '@ionic/vue-router'
import type { RouteRecordRaw } from 'vue-router'

import BiometryView from '../components/biometry-view.vue'

const routes: RouteRecordRaw[] = [
  {
    path: '/',
    // typescript-eslint cannot type a .vue import
    // eslint-disable-next-line @typescript-eslint/no-unsafe-assignment
    component: BiometryView,
  },
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
})

export default router
