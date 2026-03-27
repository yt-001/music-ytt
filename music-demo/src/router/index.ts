import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: () => import('../pages/Home.vue'),
    },
    {
      path: '/starlight',
      name: 'starlight',
      component: () => import('../pages/Starlight.vue'),
    },
    {
      path: '/community',
      name: 'community',
      component: () => import('../pages/Community.vue'),
    },
    {
      path: '/profile',
      name: 'profile',
      component: () => import('../pages/Profile.vue'),
    },
  ],
})

export default router
