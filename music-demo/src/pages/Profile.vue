<script setup lang="ts">
</script>

<template>
  <div class="min-h-screen pb-20">
    <!-- TopAppBar -->
    <nav class="fixed top-0 w-full z-50 bg-surface/80 backdrop-blur-xl">
      <div class="flex items-end justify-between px-6 pb-4 pt-12 md:px-12 md:pb-8 w-full max-w-screen-2xl mx-auto">
        <div class="flex items-center gap-4">
          <button class="text-on-surface/60 hover:bg-surface-container-low transition-colors p-2 rounded-full active:scale-95">
            <span class="material-symbols-outlined">menu</span>
          </button>
          <h1 class="font-headline font-bold text-3xl tracking-tight text-primary">我的</h1>
        </div>
        <div class="flex items-center gap-3">
          <button class="text-on-surface/60 hover:bg-surface-container-low transition-colors p-2 rounded-full active:scale-95">
            <span class="material-symbols-outlined">search</span>
          </button>
        </div>
      </div>
    </nav>

    <main class="pt-32 px-6 md:px-12 max-w-screen-2xl mx-auto pb-32">
      <!-- User Profile Header -->
      <section class="mb-12">
        <div class="flex flex-col md:flex-row items-center md:items-start gap-8">
          <div class="relative group">
            <div class="w-32 h-32 md:w-48 md:h-48 rounded-full overflow-hidden bg-surface-container-highest ring-4 ring-primary/10">
              <img alt="用户头像" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuA2AX7O65nsE12tUN3I3Lb8Y9GdPYMF5Avnx958un7-LMO0_78j8FqTEc9ernk97Y1YWEWXIg2_u3ll5X32_DMQT14Pas9tgTucxq8KfxNRoJNizdUloQsJCBV5FcFAgMD95__P9jW3H1VzBT9rxVWBbCW0CnjSeZWN_eXf68p3WHxwaqe-9Pd_472t86iyHjavB4dA6pyxr8boMl_GDb0CXZcVfR3phY5p0V5j-M21CqVCEN4YsFx3OawIp_M-zD1e5c0vIGbPjK-Y" />
            </div>
            <div class="absolute -bottom-2 -right-2 bg-primary text-on-primary px-3 py-1 rounded-full text-sm font-bold shadow-lg">
              Lv. 8
            </div>
          </div>
          <div class="flex flex-col text-center md:text-left">
            <div class="flex flex-wrap items-center justify-center md:justify-start gap-3 mb-2">
              <h2 class="font-headline text-4xl font-extrabold tracking-tight text-on-surface">Alex Rivera</h2>
              <span class="bg-secondary-container text-on-secondary-container px-3 py-0.5 rounded-full text-[10px] uppercase font-black tracking-widest">Premium</span>
            </div>
            <p class="font-body text-on-surface-variant mb-6 text-lg">Curating the sound of quiet mornings & neon nights.</p>
            <div class="flex gap-8 justify-center md:justify-start">
              <div class="flex flex-col">
                <span class="font-headline text-xl font-bold">1,284</span>
                <span class="font-label text-xs uppercase tracking-widest text-on-surface-variant/70">粉丝</span>
              </div>
              <div class="flex flex-col">
                <span class="font-headline text-xl font-bold">492</span>
                <span class="font-label text-xs uppercase tracking-widest text-on-surface-variant/70">关注</span>
              </div>
              <div class="flex flex-col">
                <span class="font-headline text-xl font-bold">12</span>
                <span class="font-label text-xs uppercase tracking-widest text-on-surface-variant/70">歌单</span>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- Library Action Grid -->
      <section class="mb-16">
        <h3 class="font-headline text-2xl font-bold mb-6 flex items-center gap-2">
          <span class="w-8 h-[2px] bg-primary"></span>
          音乐库
        </h3>
        <div class="grid grid-cols-2 lg:grid-cols-4 gap-4">
          <div class="bg-surface-container-low p-6 rounded-xl hover:bg-surface-container transition-colors cursor-pointer group">
            <span class="material-symbols-outlined text-primary text-3xl mb-4 transition-transform group-hover:-translate-y-1">favorite</span>
            <h4 class="font-headline font-bold text-lg">我喜欢</h4>
            <p class="text-xs text-on-surface-variant">342 首歌曲</p>
          </div>
          <div class="bg-surface-container-low p-6 rounded-xl hover:bg-surface-container transition-colors cursor-pointer group">
            <span class="material-symbols-outlined text-secondary text-3xl mb-4 transition-transform group-hover:-translate-y-1">download_for_offline</span>
            <h4 class="font-headline font-bold text-lg">本地音乐</h4>
            <p class="text-xs text-on-surface-variant">128 首歌曲</p>
          </div>
          <div class="bg-surface-container-low p-6 rounded-xl hover:bg-surface-container transition-colors cursor-pointer group">
            <span class="material-symbols-outlined text-tertiary text-3xl mb-4 transition-transform group-hover:-translate-y-1">podcasts</span>
            <h4 class="font-headline font-bold text-lg">播客</h4>
            <p class="text-xs text-on-surface-variant">14 个节目</p>
          </div>
          <div class="bg-surface-container-low p-6 rounded-xl hover:bg-surface-container transition-colors cursor-pointer group">
            <span class="material-symbols-outlined text-primary text-3xl mb-4 transition-transform group-hover:-translate-y-1">album</span>
            <h4 class="font-headline font-bold text-lg">专辑</h4>
            <p class="text-xs text-on-surface-variant">56 个收藏</p>
          </div>
        </div>
      </section>

      <!-- Recently Played -->
      <section class="mb-16 overflow-hidden">
        <div class="flex justify-between items-end mb-6">
          <h3 class="font-headline text-2xl font-bold">最近播放</h3>
          <button class="text-primary font-bold text-sm hover:underline">全部</button>
        </div>
        <div class="flex gap-6 overflow-x-auto hide-scrollbar pb-4 -mx-2 px-2">
          <div class="flex-shrink-0 w-40 group">
            <div class="relative w-40 h-40 rounded-xl overflow-hidden mb-3 shadow-sm group-hover:shadow-lg transition-shadow">
              <img alt="Album Cover" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuBN02BsrEN3eCfsxd_aNvy8pensBb6asyYXK5wA8HP4cQ7t7KR_46j8hEdeFZuvzy_yXRpwdMQe6tK31ZNVgK-oAsGkH4L5so5-wchqN2i-aukigXzXVbZYXZpHocg8mCUErNN8w7sPRC1h1OKaLNz6YhgyaG2M9v-x50BHBgruSy9IV7m0j-jbXzY6_eTBM7dpmqTbx2nSifTzgHKH0YuFNh5n7svS-XvpMIP7ZfJu9UYvVHbldzAB7zAZn4YXNSF7gDARpji62BV1" />
              <div class="absolute inset-0 bg-black/20 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center">
                <span class="material-symbols-outlined text-white text-4xl" style="font-variation-settings: 'FILL' 1;">play_circle</span>
              </div>
            </div>
            <h5 class="font-headline font-bold text-sm truncate">Midnight City</h5>
            <p class="font-body text-xs text-on-surface-variant truncate">M83</p>
          </div>
          <div class="flex-shrink-0 w-40 group">
            <div class="relative w-40 h-40 rounded-xl overflow-hidden mb-3 shadow-sm group-hover:shadow-lg transition-shadow">
              <img alt="Album Cover" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuB4mDYQH9PO2spceuS8Hl7MOo56mGDfiulhzlnt-PPy1-dc8x0p1gMPpz-oqHYVcxfwhPD3ERFbwG0W4eJJ9j1IZTlwIUydmaPh9WBEOnwQWJXHyCfN9_3ZCW7Wwg_cTmKQuCbJ3_gB6Z8p37TA3FS-SzdKySC92iN8ZwEUTr2yBBPPvKG-GOCj5vZVmSmUUh9GDJXaB8kkBeXHVV2rT5D3z02If8virqhy9vrQZINdnoEEBom6bhMvODs7phHshF3k47_S2rEMSJUl" />
              <div class="absolute inset-0 bg-black/20 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center">
                <span class="material-symbols-outlined text-white text-4xl" style="font-variation-settings: 'FILL' 1;">play_circle</span>
              </div>
            </div>
            <h5 class="font-headline font-bold text-sm truncate">Golden Hour</h5>
            <p class="font-body text-xs text-on-surface-variant truncate">Kacey Musgraves</p>
          </div>
          <div class="flex-shrink-0 w-40 group">
            <div class="relative w-40 h-40 rounded-xl overflow-hidden mb-3 shadow-sm group-hover:shadow-lg transition-shadow">
              <img alt="Album Cover" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDGRNbCq9I4PWlWKTE_NZ_maaVlXPcY9nHfXOuwuoX-n0oqPz2emp3aFZZi6YfSGqzE0KE_5A0satt_OT6TSy2utFqo_B6dpTC7zdbqmr343W_PaXqPwa958OTGqqWqV6kq9Tu-QE-9yRI-uRqDJQBZqau8lxkYAOCnBm7JVxBRxFAmldFQ3by5GtZSSVxZ654iRJzFDkSSPhVsM3zea_7Re79Vlii1URRoptBTcnpEcwLeR8jI3gny7MoR5wzdXSNMJK9SgIj6BeIB" />
              <div class="absolute inset-0 bg-black/20 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center">
                <span class="material-symbols-outlined text-white text-4xl" style="font-variation-settings: 'FILL' 1;">play_circle</span>
              </div>
            </div>
            <h5 class="font-headline font-bold text-sm truncate">Blue Train</h5>
            <p class="font-body text-xs text-on-surface-variant truncate">John Coltrane</p>
          </div>
        </div>
      </section>

      <!-- Created Playlists -->
      <section class="mb-20">
        <div class="flex justify-between items-end mb-8">
          <h3 class="font-headline text-2xl font-bold">我的歌单</h3>
          <button class="bg-primary text-on-primary px-4 py-2 rounded-full font-bold text-sm flex items-center gap-2 active:scale-95 transition-transform">
            <span class="material-symbols-outlined text-lg">add</span> 新建歌单
          </button>
        </div>
        <div class="space-y-4">
          <div class="flex items-center gap-4 p-3 rounded-2xl hover:bg-surface-container-low group transition-all">
            <div class="w-16 h-16 rounded-lg overflow-hidden flex-shrink-0">
              <img alt="Playlist Cover" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDWbqfbmfTCGcy5fE84Bfkg1pxv4AY7gz7GNkOy9KJESQ3NtwIphEJ7OnCm2qk7t1WxERmF_LHyTf5-C5LoKOdXRrcRS9lfD1uvgVS4fZmRB080Z8D_opU0uqrj6WTRc49GD2EeKuM86foYh-wMlZ_ME6YOXPlJGxVdN94Fr70C9nU9RmwJSL9bafEy9dI5pPmwXzG5EwaOK0Mv1BKvk9KoewVq6SH7qo3-hgeIAfCBGdNMJ6iCqq4DhTQWYHK2ybH8vrFTkmjmJyW1" />
            </div>
            <div class="flex-1 min-w-0">
              <h4 class="font-headline font-bold text-base truncate">Late Night Sessions</h4>
              <div class="flex items-center gap-2 text-xs text-on-surface-variant">
                <span>42 首歌曲</span>
                <span class="w-1 h-1 rounded-full bg-outline-variant/50"></span>
                <span>由 Alex Rivera</span>
              </div>
            </div>
            <button class="flex items-center justify-center w-10 h-10 rounded-full hover:bg-surface-container transition-colors opacity-0 group-hover:opacity-100">
              <span class="material-symbols-outlined text-on-surface-variant">edit</span>
            </button>
          </div>
          <div class="flex items-center gap-4 p-3 rounded-2xl hover:bg-surface-container-low group transition-all">
            <div class="w-16 h-16 rounded-lg overflow-hidden flex-shrink-0">
              <img alt="Playlist Cover" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDc70NS342_5M8aNroCBOOllCnyJZ0hObwyqbNzzX1f34e2f_KtjnzU_gWoqkvHV04qpur_pYaMhCXKrIU1KhFl-G9Hc0evtkxM9ovPmo0fDUQYHvzed8kTzGC1tlrc4yoUEDHSnkvQjtPtT3ZdkFa23PnAIbeQA0nqYQh5M733datrxLG18fAafHCY4faWdaqGaU3AeRJLJAFMiu8G6Z0ZCuyKMXzQp-Gce20kFW8BQXkmi5RxpRjqE3JMKXzN5vg8ZbL2DxH1jLPe" />
            </div>
            <div class="flex-1 min-w-0">
              <h4 class="font-headline font-bold text-base truncate">Rainy Coffee House</h4>
              <div class="flex items-center gap-2 text-xs text-on-surface-variant">
                <span>85 首歌曲</span>
                <span class="w-1 h-1 rounded-full bg-outline-variant/50"></span>
                <span>由 Alex Rivera</span>
              </div>
            </div>
            <button class="flex items-center justify-center w-10 h-10 rounded-full hover:bg-surface-container transition-colors opacity-0 group-hover:opacity-100">
              <span class="material-symbols-outlined text-on-surface-variant">edit</span>
            </button>
          </div>
        </div>
      </section>
    </main>

    <!-- Watermark Branding -->
    <div class="fixed top-1/4 -right-12 opacity-[0.03] pointer-events-none -z-10 rotate-12">
      <span class="material-symbols-outlined text-[300px]">coffee</span>
    </div>
  </div>
</template>
