<script setup lang="ts">
</script>

<template>
  <div class="min-h-screen pb-20">
    <!-- TopAppBar -->
    <header class="fixed top-0 w-full z-50 bg-surface/80 backdrop-blur-xl">
      <div class="flex items-end justify-between px-6 pb-4 pt-12 md:px-12 md:pb-8 w-full max-w-screen-2xl mx-auto">
        <div class="flex items-center gap-4">
          <span class="material-symbols-outlined text-primary text-2xl cursor-pointer">menu</span>
          <h1 class="font-headline font-bold text-3xl tracking-tight text-primary">动态</h1>
        </div>
        <div class="flex items-center gap-6">
          <span class="material-symbols-outlined text-primary text-2xl cursor-pointer">search</span>
        </div>
      </div>
    </header>

    <main class="pt-32 md:pt-40 px-6 md:px-12 max-w-screen-2xl mx-auto space-y-12">
      <!-- Tournament Banner -->
      <section class="relative h-[265px] min-h-[300px] w-full rounded-xl overflow-hidden shadow-sm group">
        <img class="absolute inset-0 w-full h-full object-cover transition-transform duration-700 group-hover:scale-105" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDy40nBUhXkkPp6bELX_JbJYw-gJghHDQaRVyCQuVAV8CT8g3pcvWMfzE9nmFqDEMWUACRJZudyW8Oum-I54U2Vex84b3unzGo1ef138aVgCRG0-r8JoaExMxJMbSEKkvp_RXqdwlpH4ALfdtssYmjK-zF9gNkAhkuUbd25Avh5PlPEdJ5R2iLdjZwrD9-Qyo4OLiq-AIO6kz42ZJpc93OyvgLlmHyF2rvpjArL8j05nxzlmoq45q96gnK5U2Vq98oOe3gMz4vVON9R" />
        <div class="absolute inset-0 bg-gradient-to-t from-black/80 via-black/20 to-transparent"></div>
        <div class="absolute top-6 left-6 flex items-center gap-3">
          <div class="bg-error px-4 py-1.5 rounded-full flex items-center gap-2 shadow-lg">
            <span class="w-2 h-2 rounded-full bg-white animate-pulse"></span>
            <span class="text-white font-headline font-bold text-xs uppercase tracking-widest">正在直播</span>
          </div>
          <div class="glass-panel px-4 py-1.5 rounded-full flex items-center gap-2">
            <span class="material-symbols-outlined text-primary text-sm" style="font-variation-settings: 'FILL' 1;">group</span>
            <span class="text-on-surface font-bold text-sm tracking-tight">1.24万 观众</span>
          </div>
        </div>
        <div class="absolute bottom-8 left-8 right-8 flex flex-col md:flex-row md:items-end justify-between gap-6">
          <div class="max-w-xl">
            <span class="text-secondary font-headline font-extrabold uppercase tracking-[0.2em] text-xs mb-2 block">全球邀请赛</span>
            <h2 class="text-white font-headline font-extrabold text-4xl md:text-5xl leading-none">深夜共振决赛</h2>
          </div>
          <button class="signature-gradient text-on-primary px-10 py-4 rounded-full font-headline font-bold text-lg shadow-xl hover:scale-105 transition-transform active:scale-95 flex items-center gap-2 self-start md:self-auto">
            观看直播
            <span class="material-symbols-outlined">play_circle</span>
          </button>
        </div>
      </section>

      <!-- Rising Stars Grid -->
      <section class="space-y-8">
        <div class="flex items-center justify-between">
          <div>
            <h3 class="font-headline font-extrabold text-2xl text-on-surface tracking-tight">新晋主播</h3>
            <p class="text-on-surface-variant font-body text-sm mt-1">发现下一代声音策展人。</p>
          </div>
          <button class="text-primary font-headline font-bold text-sm hover:underline">查看全部</button>
        </div>
        <div class="grid grid-cols-2 lg:grid-cols-4 gap-6">
          <div class="group relative aspect-[3/4] rounded-xl overflow-hidden bg-surface-container-low shadow-sm transition-all hover:-translate-y-1">
            <img class="absolute inset-0 w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuD6Np5AFkrTh3aZ3a6B02WCfh6PbZDeUY__Y_gzEDDmiKP_rCxTD_FgceXsa0fGf2-EHc4dd926jA-R1-b0q0-2Eed377hrxuRtZmbIKeJoGDt2XLz5956D51kBEVSZyHKsGO7_r1WFP4W1yyQCc8zEqtKCEFDxSZUbI1wGJP4rWYHHxoo3aiWB7i5Oc-f__1xVkENmHtgkx4oF5_94ycP-9-wFI5djEz4Jf0v1-Pg43N1W-5Y_1fMdkWk_KvUu4gBTg7wQuxn_WqkY" />
            <div class="absolute inset-0 bg-gradient-to-t from-on-surface/90 via-transparent to-transparent opacity-80"></div>
            <div class="absolute top-4 left-4">
              <div class="bg-error text-white text-[10px] font-bold px-2 py-0.5 rounded-sm uppercase">直播</div>
            </div>
            <div class="absolute bottom-0 p-5 w-full space-y-3">
              <div>
                <p class="text-white font-headline font-bold text-lg leading-tight">Luna Velour</p>
                <div class="flex items-center gap-1.5 text-white/70 text-xs">
                  <span class="material-symbols-outlined text-[14px]">visibility</span>
                  <span>3.6k</span>
                </div>
              </div>
              <button class="w-full py-2.5 rounded-xl bg-white/20 backdrop-blur-md text-white font-headline font-bold text-sm hover:bg-white/30 transition-colors">进入房间</button>
            </div>
          </div>
          <div class="group relative aspect-[3/4] rounded-xl overflow-hidden bg-surface-container-low shadow-sm transition-all hover:-translate-y-1">
            <img class="absolute inset-0 w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuA2rPi8TyGnvN03UTsY4F8zIx_DTog1M-mDqxNSGyVYNmN8ujgNSOMs3I7st356diA_mKxjjHNZuqTDOp6z5kpNWWAxbh9iJBN6BKN4escHBEIm_OF9Z6hKYIWNorqXaPCtKlouw8KwhLkyW8i1AcXKNZGMwHxERVFTGYL8dc1y4mkYKDFPSTcnw1RrRQmpb1xbdLVZVyfwjvDXLkXBJQKgaISkckyj_6xHe8ou-xFGVa3PfAdge7MrxDcMWLCempO9M7pODFG7n9C9" />
            <div class="absolute inset-0 bg-gradient-to-t from-on-surface/90 via-transparent to-transparent opacity-80"></div>
            <div class="absolute top-4 left-4">
              <div class="bg-error text-white text-[10px] font-bold px-2 py-0.5 rounded-sm uppercase">直播</div>
            </div>
            <div class="absolute bottom-0 p-5 w-full space-y-3">
              <div>
                <p class="text-white font-headline font-bold text-lg leading-tight">Synth Theory</p>
                <div class="flex items-center gap-1.5 text-white/70 text-xs">
                  <span class="material-symbols-outlined text-[14px]">visibility</span>
                  <span>1.2k</span>
                </div>
              </div>
              <button class="w-full py-2.5 rounded-xl bg-white/20 backdrop-blur-md text-white font-headline font-bold text-sm hover:bg-white/30 transition-colors">进入房间</button>
            </div>
          </div>
          <div class="group relative aspect-[3/4] rounded-xl overflow-hidden bg-surface-container-low shadow-sm transition-all hover:-translate-y-1">
            <img class="absolute inset-0 w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDLlIxQ2fQAqH3OzGgYyzXzfpbB5XHeUzDHfY1I6-Baamgg2MOwJYBxtSCmIiyMPtyjKO7frXobP7S4mR4zCoac1KGs6cb6orptAilzT5Lyma0_31dWq0zu16DfCda4jrq8EfIG32Vaqj9ddAnXG3tc7pchoIDmZf-iVrSO104hIxM1YG22k2Pq3PVofVsaxSODIDL0K1pzrvRbs2Xbai_90V3hiWxBCFhhvXBwHFdQeSRKyGXslkN89hAhSst-uInn0H5JGrqH8L8y" />
            <div class="absolute inset-0 bg-gradient-to-t from-on-surface/90 via-transparent to-transparent opacity-80"></div>
            <div class="absolute top-4 left-4">
              <div class="bg-error text-white text-[10px] font-bold px-2 py-0.5 rounded-sm uppercase">直播</div>
            </div>
            <div class="absolute bottom-0 p-5 w-full space-y-3">
              <div>
                <p class="text-white font-headline font-bold text-lg leading-tight">Vinyl Voyages</p>
                <div class="flex items-center gap-1.5 text-white/70 text-xs">
                  <span class="material-symbols-outlined text-[14px]">visibility</span>
                  <span>892</span>
                </div>
              </div>
              <button class="w-full py-2.5 rounded-xl bg-white/20 backdrop-blur-md text-white font-headline font-bold text-sm hover:bg-white/30 transition-colors">进入房间</button>
            </div>
          </div>
          <div class="group relative aspect-[3/4] rounded-xl overflow-hidden bg-surface-container-low shadow-sm transition-all hover:-translate-y-1">
            <img class="absolute inset-0 w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuD5ujJ5fCUSnArcXiV5l2-W5ndhkGkn0v3gD0EzPdRCoeEcCICswtNEIntMc0hqEDkjzzBfyoH4JlSx9MuppkhkjJjJc76PXK5Wd3GkEwHALmCKW_7wujxT3vsTHGUCHolTk3xomG1XIJpUXeR7mb6dg5O-0MtQKv583LraBt8kWm9oRS5uFOMRKeVHuNbyJAtNObQur0hattDIMs79aisfzN3NLJ1p03ZQ93ntj3eJQMfKpJchPc0QgDubI9K4alYXLyueuwAje5Uk" />
            <div class="absolute inset-0 bg-gradient-to-t from-on-surface/90 via-transparent to-transparent opacity-80"></div>
            <div class="absolute top-4 left-4">
              <div class="bg-error text-white text-[10px] font-bold px-2 py-0.5 rounded-sm uppercase">直播</div>
            </div>
            <div class="absolute bottom-0 p-5 w-full space-y-3">
              <div>
                <p class="text-white font-headline font-bold text-lg leading-tight">Echo Soul</p>
                <div class="flex items-center gap-1.5 text-white/70 text-xs">
                  <span class="material-symbols-outlined text-[14px]">visibility</span>
                  <span>4.1k</span>
                </div>
              </div>
              <button class="w-full py-2.5 rounded-xl bg-white/20 backdrop-blur-md text-white font-headline font-bold text-sm hover:bg-white/30 transition-colors">进入房间</button>
            </div>
          </div>
        </div>
      </section>

      <!-- Social Activity Feed -->
      <section class="grid grid-cols-1 lg:grid-cols-3 gap-8">
        <div class="lg:col-span-2 space-y-6">
          <div class="flex items-center gap-3">
            <span class="material-symbols-outlined text-tertiary text-3xl">coffee</span>
            <h3 class="font-headline font-extrabold text-2xl text-on-surface tracking-tight">好友动态</h3>
          </div>
          <div class="space-y-4">
            <div class="bg-surface-container-low p-6 rounded-2xl flex items-center gap-5 group hover:bg-surface-container transition-colors">
              <div class="relative">
                <img class="w-16 h-16 rounded-full object-cover border-2 border-primary" src="https://lh3.googleusercontent.com/aida-public/AB6AXuCOqtZmBfuYMKoYtI7U05l8aAV1DhEb5eGQEGWkL5c1YzveOaK3U_ljH8S_ajl4myAvNpjAf0lDPDR6w4aLFZH15y9PViCjyd9Rnkmt4tO7dHryo1FTsxly3oFRVyeYTdWAhAQfoZk-tJhxslLcKdzMGtfIeLrXtGwQNrgVlFTBLeY-IoxODXptLsWLrrfij6BRvwLxm3WIPYU6JcOk17ItirBTiLk128splBxSJwLzB9XmBXW7hnceORonMBEaJWG0nnnw2K3fVFLv" />
                <div class="absolute bottom-0 right-0 w-5 h-5 bg-primary border-2 border-surface-container-low rounded-full"></div>
              </div>
              <div class="flex-1 min-w-0">
                <p class="text-on-surface font-headline font-bold text-base">马库斯 <span class="text-on-surface-variant font-normal">正在收听</span></p>
                <h4 class="text-primary font-bold truncate">Ocean Drive — Midnight Remix</h4>
                <p class="text-on-surface-variant text-xs mt-1">2分钟前</p>
              </div>
              <span class="material-symbols-outlined text-on-surface-variant opacity-0 group-hover:opacity-100 transition-opacity">chevron_right</span>
            </div>
            <div class="bg-surface-container-low p-6 rounded-2xl flex items-center gap-5 group hover:bg-surface-container transition-colors">
              <div class="relative">
                <img class="w-16 h-16 rounded-full object-cover border-2 border-tertiary" src="https://lh3.googleusercontent.com/aida-public/AB6AXuD4OTsCyjOlRiktQjc9cJVFO8zS377zZCBy7RPQPlUGQVvFSKJsDxOnWdHZbzVhxrEtLhE-SqjUBYZnSM_ByB-hgJbD6egd_RQD8IwezIS0BN-camWNmNWg1999-xC52JtlmjWjdnzL_5L_rpVLhKfMZUItRFgdSsv0tDqTHkbQP89s6Q5mKZmjLC-Mi3LOo536IM0OiE2UaowKlvCLKiO-NDXN_xLMqW7AaaHuHfAkyAO1dFxne31itTsRkd2ZCXlEcjWk7fLYD827" />
                <div class="absolute bottom-0 right-0 w-5 h-5 bg-tertiary border-2 border-surface-container-low rounded-full"></div>
              </div>
              <div class="flex-1 min-w-0">
                <p class="text-on-surface font-headline font-bold text-base">埃琳娜 <span class="text-on-surface-variant font-normal">正在收听</span></p>
                <h4 class="text-tertiary font-bold truncate">Velvet Mornings — EP</h4>
                <p class="text-on-surface-variant text-xs mt-1">15分钟前</p>
              </div>
              <span class="material-symbols-outlined text-on-surface-variant opacity-0 group-hover:opacity-100 transition-opacity">chevron_right</span>
            </div>
          </div>
        </div>

        <!-- Community Spotlight -->
        <div class="space-y-6">
          <div class="bg-primary-container/20 p-8 rounded-3xl border border-primary/10">
            <h3 class="font-headline font-extrabold text-xl text-primary mb-4">Daily 30 社区</h3>
            <p class="text-on-primary-container text-sm leading-relaxed mb-6">加入 4.2k 名成员的每日精选收听圈，分享你对今日推荐的看法。</p>
            <button class="w-full py-4 bg-primary text-on-primary rounded-2xl font-headline font-bold hover:shadow-lg transition-shadow">加入讨论</button>
          </div>
          <div class="relative overflow-hidden p-8 rounded-3xl bg-secondary-container/30">
            <span class="material-symbols-outlined absolute -right-4 -bottom-4 text-9xl text-secondary/10 opacity-40">owl</span>
            <h3 class="font-headline font-extrabold text-xl text-secondary mb-2">雷达更新</h3>
            <p class="text-on-secondary-container text-sm">你的专属雷达中有 3 个全新的独家曲目等候探索。</p>
            <button class="mt-4 text-secondary font-bold flex items-center gap-1 group">
              查看我的雷达
              <span class="material-symbols-outlined group-hover:translate-x-1 transition-transform">arrow_forward</span>
            </button>
          </div>
        </div>
      </section>
    </main>

    <!-- Floating Mini Player -->
    <div class="fixed bottom-[88px] left-1/2 -translate-x-1/2 w-[90%] max-w-lg glass-panel p-4 rounded-2xl flex items-center gap-4 shadow-2xl z-40 border border-white/20">
      <div class="w-12 h-12 rounded-lg bg-surface-container overflow-hidden">
        <img class="w-full h-full object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuCyar2PxIUNUEnU00jrOIow_dUno5GcMMIzoQrPHParuullojbcNwEhvzx7xPOtrewipM62vZKTXo77Ixcl65S0q0v_PLQuj_Ihl8kWpFn5US5jpebTuVgA8tpjietTdILmglucBjP0SyWX_Rw1gint1vf9lQGRHQzMCSo9uRbV_yWWtEKEl5Gjup-tJ67mSoTtPsuSCD3CfjJho-kirfAGjljIxfQMckp44Qppr8lTzU5e0plGRzj4M4LK2ko6GGn3WBdhkb9AGtia" />
      </div>
      <div class="flex-1">
        <p class="text-on-surface font-bold text-sm truncate">Ephemeral Pulse</p>
        <p class="text-on-surface-variant text-xs truncate">Solitude • 正在收听</p>
      </div>
      <div class="flex items-center gap-3">
        <span class="material-symbols-outlined text-primary text-3xl cursor-pointer" style="font-variation-settings: 'FILL' 1;">pause_circle</span>
      </div>
    </div>
  </div>
</template>
