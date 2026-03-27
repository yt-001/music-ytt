<script setup lang="ts">
import { useRoute } from 'vue-router'

const route = useRoute()

const navItems = [
  { path: '/', name: '首页', icon: 'album' },
  { path: '/starlight', name: '星光', icon: 'auto_awesome' },
  { path: '/community', name: '社区', icon: 'coffee' },
  { path: '/profile', name: '我的', icon: 'pets' },
]

const isActive = (path: string) => {
  if (path === '/') {
    return route.path === '/'
  }
  return route.path.startsWith(path)
}
</script>

<template>
  <nav class="fixed bottom-0 left-0 right-0 z-[100] bg-surface/85 backdrop-blur-md border-t border-outline-variant/20">
    <div class="flex justify-around items-center h-[60px] max-w-screen-2xl mx-auto px-2 md:px-24">
      <RouterLink
        v-for="item in navItems"
        :key="item.path"
        :to="item.path"
        class="flex flex-col items-center justify-center min-w-[56px] md:min-w-[64px] py-2 transition-transform active:scale-90"
        :class="isActive(item.path) ? 'bg-primary-container/25 text-primary rounded-2xl' : 'text-on-surface/50 hover:text-primary'"
      >
        <span
          class="material-symbols-outlined"
          :style="isActive(item.path) ? 'font-variation-settings: FILL 1' : ''"
        >{{ item.icon }}</span>
        <span class="text-[10px] font-bold tracking-wider mt-1">{{ item.name }}</span>
      </RouterLink>
    </div>
  </nav>
</template>
