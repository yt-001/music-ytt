<script setup lang="ts">
</script>

<template>
  <div class="min-h-screen pb-20">
    <!-- TopAppBar -->
    <header class="fixed top-0 w-full z-50 bg-surface/80 backdrop-blur-xl">
      <div class="flex items-end justify-between px-6 pb-4 pt-12 md:px-12 md:pb-8 w-full max-w-screen-2xl mx-auto">
        <div class="flex items-center gap-4">
          <span class="material-symbols-outlined text-primary cursor-pointer hover:bg-surface-container-low transition-colors p-2 rounded-xl active:scale-95">menu</span>
          <h1 class="font-headline font-bold text-3xl tracking-tight text-primary">星光</h1>
        </div>
        <div class="flex items-center gap-2">
          <span class="material-symbols-outlined text-primary cursor-pointer hover:bg-surface-container-low transition-colors p-2 rounded-xl active:scale-95">search</span>
        </div>
      </div>
    </header>

    <main class="pt-32 max-w-screen-2xl mx-auto px-4 md:px-12 space-y-12">
      <!-- Hero Banner -->
      <section class="relative h-[309px] min-h-[300px] w-full rounded-3xl overflow-hidden bg-primary-dim group">
        <div class="absolute inset-0 bg-gradient-to-tr from-primary via-primary/40 to-transparent z-10"></div>
        <img
          alt="Cyberpunk racing event visual"
          class="absolute inset-0 w-full h-full object-cover transition-transform duration-700 group-hover:scale-105"
          src="https://lh3.googleusercontent.com/aida-public/AB6AXuD_1m3JBIvsN-uiAJyIDMbxZTdOxy_od4IKbwHu0EfqWkiHP8GDbaAVYadOUQz9OwSa1l_CQpRyZt9HzC7zcooObGmJFqG-qSBV-mMcdMLC4iRxkvj4LyWT6gvFvdkbjkim9iqeQoyuE0VaYzJZq1eF_ApWsEmtwDQOGPuUc8e9FxDCYr6Vz4VBrSU2mzS5_4If4_uKCVFP-wXlz26vOz5P6TQl7gB9k5iuVxTY_ZJYJLbUVFJXfrdvMewvXank3RKEFdL_azgFLChJ"
        />
        <div class="absolute inset-0 z-20 flex flex-col justify-end p-8 md:p-12">
          <span class="inline-block px-3 py-1 bg-primary-container text-on-primary-container font-headline font-bold text-xs uppercase tracking-widest rounded-full w-fit mb-4">直播活动</span>
          <h2 class="font-headline font-extrabold text-4xl md:text-6xl text-white leading-none tracking-tighter mb-2">ALPHA DRIVE ONE</h2>
          <p class="font-body text-white/80 text-lg max-w-xl">加入星光社区，体验终极数字驻场。限量外设现已发售。</p>
          <div class="mt-6 flex gap-4">
            <button class="px-8 py-3 bg-white text-primary font-headline font-bold rounded-full hover:bg-surface transition-all active:scale-95 shadow-lg">进入大厅</button>
            <button class="px-8 py-3 bg-transparent border-2 border-white/30 text-white font-headline font-bold rounded-full hover:bg-white/10 transition-all backdrop-blur-md">活动详情</button>
          </div>
        </div>
      </section>

      <!-- Action Icons Grid -->
      <section class="grid grid-cols-2 md:grid-cols-4 gap-4 md:gap-6">
        <div class="bg-surface-container-low p-6 rounded-[2rem] flex flex-col items-center justify-center text-center gap-4 hover:bg-primary-container/30 transition-all cursor-pointer group">
          <div class="w-16 h-16 rounded-2xl bg-primary-container flex items-center justify-center text-primary group-hover:scale-110 transition-transform">
            <span class="material-symbols-outlined !text-4xl">headset_mic</span>
          </div>
          <span class="font-headline font-bold text-on-surface text-sm">音频外设</span>
        </div>
        <div class="bg-surface-container-low p-6 rounded-[2rem] flex flex-col items-center justify-center text-center gap-4 hover:bg-primary-container/30 transition-all cursor-pointer group">
          <div class="w-16 h-16 rounded-2xl bg-primary-container flex items-center justify-center text-primary group-hover:scale-110 transition-transform">
            <span class="material-symbols-outlined !text-4xl" style="font-variation-settings: 'FILL' 1;">style</span>
          </div>
          <span class="font-headline font-bold text-on-surface text-sm">歌词卡</span>
        </div>
        <div class="bg-surface-container-low p-6 rounded-[2rem] flex flex-col items-center justify-center text-center gap-4 hover:bg-primary-container/30 transition-all cursor-pointer group">
          <div class="w-16 h-16 rounded-2xl bg-primary-container flex items-center justify-center text-primary group-hover:scale-110 transition-transform">
            <span class="material-symbols-outlined !text-4xl">stars</span>
          </div>
          <span class="font-headline font-bold text-on-surface text-sm">周边商城</span>
        </div>
        <div class="bg-surface-container-low p-6 rounded-[2rem] flex flex-col items-center justify-center text-center gap-4 hover:bg-primary-container/30 transition-all cursor-pointer group">
          <div class="w-16 h-16 rounded-2xl bg-primary-container flex items-center justify-center text-primary group-hover:scale-110 transition-transform">
            <span class="material-symbols-outlined !text-4xl">auto_awesome</span>
          </div>
          <span class="font-headline font-bold text-on-surface text-sm">创作者中心</span>
        </div>
      </section>

      <!-- Roman Universe Promotional Card -->
      <section class="bg-tertiary rounded-[2.5rem] overflow-hidden relative min-h-[320px] md:h-[400px] flex items-center shadow-2xl">
        <div class="absolute top-0 right-0 w-1/2 h-full opacity-20 pointer-events-none">
          <span class="material-symbols-outlined !text-[300px] absolute -top-10 -right-10 text-white">toys</span>
        </div>
        <div class="relative z-10 px-8 md:px-16 w-full md:w-3/5">
          <h3 class="font-headline font-black text-white text-5xl md:text-7xl mb-4 tracking-tight">罗曼宇宙</h3>
          <p class="font-body text-on-tertiary text-lg mb-8 opacity-90 max-w-md">进入奇幻维度，收集限量头像和数字贴纸。</p>
          <button class="h-[44px] px-10 bg-on-tertiary text-tertiary font-headline font-bold rounded-full hover:bg-white transition-all active:scale-95 shadow-xl">立即进入</button>
        </div>
        <div class="hidden md:block absolute right-16 bottom-0 w-1/3 h-[90%] z-20">
          <img
            alt="Cartoon mascot"
            class="w-full h-full object-contain object-bottom transition-transform hover:rotate-3 duration-500"
            src="https://lh3.googleusercontent.com/aida-public/AB6AXuDElsrPA-VlTgLXX4X3Xogd4UQAMu88DL38DKQ1hSwPN3OgRVhdsmRw0mYnmwhzhoD53ZL9MLpCqtE478qqGc2-pUY4cD9QaCMNjQrQeS3mkfv8y6y5vGicd8hUL1Pcgwrw5tHFXka-EztDH2Z8oR9fMbPqoVEuKSaNZV1mkX7mvxcCuaoST8rvIM1cv_D6JXcawjEICyuQlN-EwOxZGyEBDzZ5VOAgLNxG4fvB4wD3TyUZn9PCWPu7TuSDgVmGt2sAIO6uRImyEDC1"
          />
        </div>
      </section>

      <!-- Top Chart List -->
      <section class="space-y-6 pb-8">
        <div class="flex items-end justify-between px-2">
          <h3 class="font-headline font-extrabold text-3xl text-on-surface tracking-tight">全球热度榜</h3>
          <button class="text-primary font-headline font-bold text-sm uppercase tracking-widest hover:underline">查看全部</button>
        </div>
        <div class="bg-surface-container-low rounded-[2rem] overflow-hidden p-2">
          <div class="flex items-center gap-4 p-4 hover:bg-surface rounded-2xl transition-all cursor-pointer group">
            <div class="w-12 text-center font-headline font-black text-2xl text-primary/40 group-hover:text-primary transition-colors">01</div>
            <div class="relative w-16 h-16 rounded-xl overflow-hidden shadow-md flex-shrink-0">
              <img alt="Album Art" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuAQ_GjXQtNE2DqrVOomkpRGlcOYPC8XeO7m_5KmKAGBRTwHBYRVesG6OhUAbmLoryI3DXJof8vPRKik-xPuXsqDlwtkgEo8AlgghYG0-RH1mC1cWtelDy29BU12pR9k-bj9kbjhFL5ZMNjxAGjOPa3V8h7kPQmNmHFYeHrEk0JRtOEVFLniVW-n0Bm3IUBAQ_KKw49xw3b9hAIG1eIKsYCs0IcBLrpMKEGjXpIDe3Nn1wOzyUSnrBpibWsRIDVxt3GvM4f3Gak0f3q-" />
              <div class="absolute inset-0 bg-black/10 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                <span class="material-symbols-outlined text-white" style="font-variation-settings: 'FILL' 1;">play_arrow</span>
              </div>
            </div>
            <div class="flex-grow min-w-0">
              <h4 class="font-headline font-bold text-on-surface truncate">Neon Velocity</h4>
              <p class="font-body text-sm text-on-surface-variant truncate">Starlight Collective</p>
            </div>
            <div class="flex items-center gap-6 px-4">
              <span class="material-symbols-outlined text-outline-variant/60">music_note</span>
              <div class="flex flex-col items-end">
                <span class="material-symbols-outlined text-primary text-sm">trending_up</span>
                <span class="font-label text-[10px] font-bold text-primary uppercase">最热</span>
              </div>
            </div>
          </div>
          <div class="flex items-center gap-4 p-4 hover:bg-surface rounded-2xl transition-all cursor-pointer group">
            <div class="w-12 text-center font-headline font-black text-2xl text-primary/40 group-hover:text-primary transition-colors">02</div>
            <div class="relative w-16 h-16 rounded-xl overflow-hidden shadow-md flex-shrink-0">
              <img alt="Album Art" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuADw8eSJao98ZIouoZ0MgiZBHbQMiwmMhkFIdrlgvMboV07HmhGxlB8_I4LJ_Q8Zr7DGFA-n03TP37ut8miwJY4apB2HQ_e_H0AJkJWmLON1CFafxtLU1NrudZVkT1Pf8qikyyi9sLINJyDHML-d-8pQvInDtsf2ykf4KS05x2VdrBf-TjWhVsJA2iw2k_Wl5_vE3ZLbJiE1T0NZjFuJnrI4FSNAoo2N5pXpNZjQZV39wljPCjS1y6vXKMY8ocErHU0vWRu7MEJGzUZ" />
              <div class="absolute inset-0 bg-black/10 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                <span class="material-symbols-outlined text-white" style="font-variation-settings: 'FILL' 1;">play_arrow</span>
              </div>
            </div>
            <div class="flex-grow min-w-0">
              <h4 class="font-headline font-bold text-on-surface truncate">Ghost Architecture</h4>
              <p class="font-body text-sm text-on-surface-variant truncate">Ethereal Mono</p>
            </div>
            <div class="flex items-center gap-6 px-4">
              <span class="material-symbols-outlined text-outline-variant/60">music_note</span>
              <div class="flex flex-col items-end">
                <span class="material-symbols-outlined text-outline-variant text-sm">trending_flat</span>
                <span class="font-label text-[10px] font-bold text-outline-variant uppercase">稳定</span>
              </div>
            </div>
          </div>
          <div class="flex items-center gap-4 p-4 hover:bg-surface rounded-2xl transition-all cursor-pointer group">
            <div class="w-12 text-center font-headline font-black text-2xl text-primary/40 group-hover:text-primary transition-colors">03</div>
            <div class="relative w-16 h-16 rounded-xl overflow-hidden shadow-md flex-shrink-0">
              <img alt="Album Art" class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuBDgMtvyY7zTtJUcdunn5WFkiIiGQHA4OpCeBkgR90AFcfbH_cLXDM1AgooeRLHUl4VU2GfxPCZCiNsnBHbK9TOIUWVb0NSHcZq5eyn3G7bbeEP-L3AyjjxUZ_h6f5D1U5Px-aXuzcReHD2DmgPgBwM6L3VA7ejP0D2LmF3kNATWXcLTKbZugwtUr5DY7FRxm1x9t-pHvk0HcTjdoASYwbA5lN8iz1VzMIK5oLdU1O7uVWeiNgYpDk4isukyb395meVYzVoLYdnh6-e" />
              <div class="absolute inset-0 bg-black/10 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity">
                <span class="material-symbols-outlined text-white" style="font-variation-settings: 'FILL' 1;">play_arrow</span>
              </div>
            </div>
            <div class="flex-grow min-w-0">
              <h4 class="font-headline font-bold text-on-surface truncate">Curated Chaos</h4>
              <p class="font-body text-sm text-on-surface-variant truncate">The Vinyl Echo</p>
            </div>
            <div class="flex items-center gap-6 px-4">
              <span class="material-symbols-outlined text-outline-variant/60">music_note</span>
              <div class="flex flex-col items-end">
                <span class="material-symbols-outlined text-error text-sm">trending_down</span>
                <span class="font-label text-[10px] font-bold text-error uppercase">下降</span>
              </div>
            </div>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>
