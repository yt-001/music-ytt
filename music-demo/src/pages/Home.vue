<script setup lang="ts">
</script>

<template>
  <div class="min-h-screen pb-20 md:pb-32">
    <!-- TopAppBar Navigation -->
    <nav class="fixed top-0 w-full z-50 bg-surface/80 backdrop-blur-xl">
      <div class="flex items-end justify-between px-6 pb-4 pt-12 md:px-12 md:pb-8 w-full max-w-screen-2xl mx-auto">
        <div class="flex items-center gap-4">
          <button class="material-symbols-outlined text-primary text-2xl cursor-pointer">menu</button>
          <h1 class="font-headline font-bold text-3xl tracking-tight text-primary">首页</h1>
        </div>
        <div class="flex items-center gap-6">
          <div class="hidden md:flex gap-8 font-label text-sm uppercase tracking-widest text-primary">
            <span class="font-bold cursor-pointer">首页</span>
            <span class="text-on-surface/60 hover:text-primary transition-colors cursor-pointer">直播</span>
            <span class="text-on-surface/60 hover:text-primary transition-colors cursor-pointer">雷达</span>
          </div>
          <button class="material-symbols-outlined text-primary text-2xl cursor-pointer">search</button>
        </div>
      </div>
    </nav>

    <main class="pt-32 md:pt-40 max-w-screen-2xl mx-auto px-6 md:px-12">
      <!-- Hero Section: New Radar -->
      <section class="relative w-full h-[265px] min-h-[320px] rounded-xl overflow-hidden mb-12 group cursor-pointer">
        <div class="absolute inset-0 bg-gradient-to-r from-primary/90 to-transparent z-10"></div>
        <img
          alt="Artist Spotlight"
          class="absolute inset-0 w-full h-full object-cover grayscale-[20%] group-hover:scale-105 transition-transform duration-700"
          src="https://lh3.googleusercontent.com/aida-public/AB4AXuAfUFWTU47Fcd6kW8DiM434dNCLcQWqKOSfEHEIg2wJGfOcFrH9TkcsuejR81jKFECPmpC9vhQg-v9XfoRY94SF-GRMbzwm7583QiUHT7Q-pEVc2OcNdiv-QBgqwbVE3NgcnZsfu6TgwjiV5oVPZBIZhFEemwP_9FBeNMMqfvkWhh66m3CrnSCZD47b6fS_owmPs2ifOVM0jW9eT5kwEenYA1bYCNYLK_yHXOA_B6_JfCacNfQpex3CxFxv21_9Aq_nu377nbfaiJOC"
        />
        <div class="relative z-20 h-full flex flex-col justify-end p-8 md:p-12">
          <span class="inline-block px-3 py-1 bg-tertiary text-on-tertiary rounded-full text-[10px] font-bold tracking-widest uppercase mb-4 w-fit">雷达推荐</span>
          <h2 class="font-headline font-extrabold text-4xl md:text-6xl text-white leading-[0.9] max-w-2xl mb-4">周杰伦：嘉年华</h2>
          <p class="font-body text-white/80 text-lg max-w-md hidden md:block">重温经典，感受划时代的华语乐坛巅峰之作。</p>
          <div class="mt-6 flex items-center gap-4">
            <button class="bg-primary text-on-primary px-8 py-3 rounded-full font-bold text-sm flex items-center gap-2 hover:scale-105 transition-transform">
              <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 1;">play_arrow</span>
              立即播放
            </button>
          </div>
        </div>
      </section>

      <!-- Playlist Grid -->
      <section class="mb-16">
        <div class="flex items-baseline justify-between mb-8">
          <h3 class="font-headline font-bold text-2xl text-on-surface">精选歌单</h3>
          <a class="font-label text-xs uppercase tracking-widest text-primary font-bold cursor-pointer">查看全部</a>
        </div>
        <div class="grid grid-cols-2 md:grid-cols-4 gap-6">
          <!-- Card 1 -->
          <div class="group cursor-pointer">
            <div class="relative aspect-square rounded-xl overflow-hidden mb-4 shadow-sm bg-surface-container-low">
              <img class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500" src="https://lh3.googleusercontent.com/aida-public/AB6AXuCQV6zZIGpWH74U0yIJfLuQHecWs8V6Hn9XE9MfgFybmgKV4IlPrNln88Z_v4RIx8VzkhN4E9TGIqgxRPdnS8JzqNNF0vFV4hoDhW_6ihzV-Zlhgatj_Z8yrU1-6R9AUc1IZUwTiY8JOcmOzpDfWBLEp3ryyTLdoo6Fc_7Cv3C59zkAh166Vaf1ohExeqbgOD3nID4ywZlNY4_-rkBrUYvdFc-gDHL54-n1lfsA9aXDiESgSnyEAAb6wLcXEUl_8E3V17vdsZCfqFT5" />
              <div class="absolute top-3 right-3 glass-panel px-2 py-1 rounded-lg flex items-center gap-1">
                <span class="material-symbols-outlined text-[14px] text-primary">headphones</span>
                <span class="text-[10px] font-bold text-on-surface">1.2M</span>
              </div>
            </div>
            <h4 class="font-headline font-bold text-lg leading-tight group-hover:text-primary transition-colors">华语流行经典</h4>
            <p class="font-body text-xs text-on-surface-variant mt-1">根据你的试听习惯推荐</p>
          </div>
          <!-- Card 2 -->
          <div class="group cursor-pointer">
            <div class="relative aspect-square rounded-xl overflow-hidden mb-4 shadow-sm bg-surface-container-low">
              <img class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDKwMnqt8dqKR_Ax8kwdZGnMnq_JkUMxhypIUxa6i492enjueu-FkXF7NOiHm5mvHD-2ec2Bz42Xcj9laKONPqX80oj_Dl8kpdTua_RcbZzwKHetl6xOgcnh0J0Yi2hLzJ9Ot_cVeuqY5XREGC5GQVjm7hbwg2llscDnY8D8zcVJOBzhJKv6KsWwmUf07BBUCspdWu_HvDaN9unOCZaj8yz0BYQn5DEevnTMHuc9G-OIKWlC4kvxV_mC9hbQI2zxxeTdBe4PrcDNaqX" />
              <div class="absolute top-3 right-3 glass-panel px-2 py-1 rounded-lg flex items-center gap-1">
                <span class="material-symbols-outlined text-[14px] text-primary">headphones</span>
                <span class="text-[10px] font-bold text-on-surface">840K</span>
              </div>
            </div>
            <h4 class="font-headline font-bold text-lg leading-tight group-hover:text-primary transition-colors">今日动感能量</h4>
            <p class="font-body text-xs text-on-surface-variant mt-1">为你定制的每日私享</p>
          </div>
          <!-- Card 3 -->
          <div class="group cursor-pointer">
            <div class="relative aspect-square rounded-xl overflow-hidden mb-4 shadow-sm bg-surface-container-low">
              <img class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500" src="https://lh3.googleusercontent.com/aida-public/AB6AXuDSk50PXM-aWKbpUImek6leAI9vly2fq_omvMi0WOsLZDb_uGsXQT6PI_-z-p-9nxgtY1BPBCcAdWrVeAIr6QZUtF86QmXxBTMlZyumKyOvWwvmtcewp_RQGa_0uv-cIBh59u5UvdGG0jJ7sSRHqB-NvK-3T49luburW7c-y36QvWcQQ2kt66SX3wXKt54G1aCw4KxIQ9IAAoVkUWIHPeWFz8i53Fc4knDRPK1WGWDmBf_jUK6W0-bUgw6xTNe4wadUP5AHmMRmkM1w" />
              <div class="absolute top-3 right-3 glass-panel px-2 py-1 rounded-lg flex items-center gap-1">
                <span class="material-symbols-outlined text-[14px] text-primary">headphones</span>
                <span class="text-[10px] font-bold text-on-surface">2.5M</span>
              </div>
            </div>
            <h4 class="font-headline font-bold text-lg leading-tight group-hover:text-primary transition-colors">深夜治愈系</h4>
            <p class="font-body text-xs text-on-surface-variant mt-1">民谣与R&B的碰撞</p>
          </div>
          <!-- Card 4 -->
          <div class="group cursor-pointer">
            <div class="relative aspect-square rounded-xl overflow-hidden mb-4 shadow-sm bg-surface-container-low">
              <img class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500" src="https://lh3.googleusercontent.com/aida-public/AB6AXuCemwDsE7xgmB4srMpHwxr4Ws8bZR6AJnxv1lSH4aSNgX0ZWD-mJ1cEK8vdCyijmMYB7mfbxyniinsy-n6eU4KU26rSMmAT6jLTegSE5RVfaZBUX3B43aArMPHD2IXHXbltHfmlfoTeHwxzw2WOUdrztN1nGyoX8PCrtydUcHCKMHCaGC2UVQ4msTtc0mPiaAziWe9y0HEvNhQJPYVKG00Asr469A4lj91_Om0lHCzmm8f1UwakwVxkNImaMyKWtTNqRnR7qnH86gvR" />
              <div class="absolute top-3 right-3 glass-panel px-2 py-1 rounded-lg flex items-center gap-1">
                <span class="material-symbols-outlined text-[14px] text-primary">headphones</span>
                <span class="text-[10px] font-bold text-on-surface">115K</span>
              </div>
            </div>
            <h4 class="font-headline font-bold text-lg leading-tight group-hover:text-primary transition-colors">复古黑胶志</h4>
            <p class="font-body text-xs text-on-surface-variant mt-1">寻找遗失的音乐碎片</p>
          </div>
        </div>
      </section>

      <!-- Trending Now List -->
      <section class="mb-24">
        <h3 class="font-headline font-bold text-2xl text-on-surface mb-8">当前热播</h3>
        <div class="space-y-4">
          <!-- Row 1 -->
          <div class="flex items-center gap-6 p-4 rounded-xl hover:bg-surface-container-low transition-colors group cursor-pointer">
            <div class="text-on-surface-variant font-headline font-bold text-lg w-6">01</div>
            <img class="w-14 h-14 rounded-lg object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuBX7yKvmGnhk3IU3_FwEb5Q9thUzp8MCMsGFUQuBlUI3iMNhysxq-lC13r15b_lfqnvCE4s_Bjnvov7WbVtN9-iZmCbOTlEhnetzhUrR9g4cpvy8-A4r7DhRsvMeSMqIW_LmLJ-mf14G4RJgPN0w-tfSYUejnPry5KdhVlvnBqWgB1ELO0PZ865UO8MnIpIC9LIz4isH7CwxEfYjptnTtErcHhca53bnY_BGv92FOxh8-AYki8ptnRz2R2YG7TbYLJ9yTIhBl5JOX2J" />
            <div class="flex-grow">
              <div class="flex items-center gap-2">
                <h5 class="font-headline font-bold text-on-surface">起风了</h5>
                <span class="material-symbols-outlined text-secondary text-[16px]" style="font-variation-settings: 'FILL' 1;">workspace_premium</span>
                <span class="text-[10px] bg-primary-container text-on-primary-container px-1.5 py-0.5 rounded font-bold uppercase tracking-tighter">Hi-Res</span>
              </div>
              <p class="font-body text-sm text-on-surface-variant">吴青峰</p>
            </div>
            <div class="hidden md:block font-body text-sm text-on-surface-variant/60">精选单曲</div>
            <div class="flex items-center gap-8">
              <span class="font-body text-sm text-on-surface-variant">5:12</span>
              <button class="material-symbols-outlined text-on-surface-variant hover:text-primary min-w-[44px]">more_horiz</button>
            </div>
          </div>
          <!-- Row 2 -->
          <div class="flex items-center gap-6 p-4 rounded-xl hover:bg-surface-container-low transition-colors group cursor-pointer">
            <div class="text-on-surface-variant font-headline font-bold text-lg w-6">02</div>
            <img class="w-14 h-14 rounded-lg object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuD_YiuEMFjjifc8HORp2ny21EQB2ACY3foqUinW6QI9625ovPOHncvWaY-RIAqN6yJq0uTpfgPA-CNj4uKq8VUEi03DDlY6IKl_RWlCj2o7eyfkNsDjDSGF2xlEWRiLJ_y812M0jnmT41BCe7x5UvK3YWDnk5darpPmKhAnvrSofpVIXkmhO12UG_gvBxdVErTES6zAAPOZYghl6d4LXlTaYjfCfVT4RKT8lYHz4IdAOLSMWn0B-XxjuS55wD4f_D-HnTo6GfkDYqTA" />
            <div class="flex-grow">
              <div class="flex items-center gap-2">
                <h5 class="font-headline font-bold text-on-surface">晴天</h5>
                <span class="text-[10px] bg-primary-container text-on-primary-container px-1.5 py-0.5 rounded font-bold uppercase tracking-tighter">Hi-Res</span>
              </div>
              <p class="font-body text-sm text-on-surface-variant">周杰伦</p>
            </div>
            <div class="hidden md:block font-body text-sm text-on-surface-variant/60">叶惠美</div>
            <div class="flex items-center gap-8">
              <span class="font-body text-sm text-on-surface-variant">4:29</span>
              <button class="material-symbols-outlined text-on-surface-variant hover:text-primary min-w-[44px]">more_horiz</button>
            </div>
          </div>
          <!-- Row 3 -->
          <div class="flex items-center gap-6 p-4 rounded-xl hover:bg-surface-container-low transition-colors group cursor-pointer">
            <div class="text-on-surface-variant font-headline font-bold text-lg w-6">03</div>
            <img class="w-14 h-14 rounded-lg object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuBEhPci6V05aIMd_p2evHDQaf2O-BsOX2Vpp2yDL3Q5MixLzxr4zPRQh71xQwAXuyAcrEcpwFKuDZakvvF5b8QH3Pk6PhyaC2n9Lz6a4PZiaObWu_Fl8jrmz9fVjT2G2bvkdcbVwSyMMjv41dF8n7KtIN3sUA_R18fMJjHY7I3vqQLbl0Rb_2fr2kmj7AKdZVrgiawF38uS8fHprNIfWItvz7wOfeHAxXiT1Re19jkIRTnT33zNAo31JjEfSuLdqYc9aWa3XbynB-r_" />
            <div class="flex-grow">
              <div class="flex items-center gap-2">
                <h5 class="font-headline font-bold text-on-surface">孤勇者</h5>
                <span class="text-[10px] bg-tertiary text-on-tertiary px-1.5 py-0.5 rounded font-bold uppercase tracking-tighter">VIP</span>
              </div>
              <p class="font-body text-sm text-on-surface-variant">陈奕迅</p>
            </div>
            <div class="hidden md:block font-body text-sm text-on-surface-variant/60">英雄联盟动画主题曲</div>
            <div class="flex items-center gap-8">
              <span class="font-body text-sm text-on-surface-variant">4:16</span>
              <button class="material-symbols-outlined text-on-surface-variant hover:text-primary min-w-[44px]">more_horiz</button>
            </div>
          </div>
        </div>
      </section>
    </main>

    <!-- Floating Mini Player (Desktop) -->
    <div class="hidden md:flex fixed bottom-20 left-1/2 -translate-x-1/2 w-[600px] max-w-[90vw] glass-panel rounded-2xl p-4 items-center gap-4 z-40 shadow-xl border border-white/20">
      <img class="w-12 h-12 rounded-lg object-cover" src="https://lh3.googleusercontent.com/aida-public/AB6AXuD_GIcLR_tGnbkJk9vdzTwqsqcN0WiJ1BpRO53croIcHPFid2vPf5cXe0U-x82ue0imEdtAA4mUWkU9RG59B_ooDuo9wIJYwOWBOx3IG4na-idPR-rAj09doew2DRfU5rDEMQYhSChrBv4mnOWiI_f2A7G-S4UKgy-4QCUK-vD44puywmxTAiiVuRowvVYMbZSVwWK5awGK71zus407sMUTaEFJvhuQY7eTe0ICgq4LOJV97j8L31MUdXRooyDp5ySi96yh6p1kr6Hy" />
      <div class="flex-grow">
        <p class="font-headline font-bold text-sm leading-none">起风了</p>
        <p class="font-body text-xs text-on-surface-variant">吴青峰</p>
        <div class="w-full h-1 bg-surface-container-highest rounded-full mt-2 relative overflow-hidden">
          <div class="absolute inset-0 bg-primary w-[45%]"></div>
        </div>
      </div>
      <div class="flex items-center gap-4">
        <button class="material-symbols-outlined text-on-surface-variant min-w-[44px]">skip_previous</button>
        <button class="material-symbols-outlined bg-primary text-on-primary p-2 rounded-full min-w-[44px]" style="font-variation-settings: 'FILL' 1;">play_arrow</button>
        <button class="material-symbols-outlined text-on-surface-variant min-w-[44px]">skip_next</button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.leading-\[0\.9\] {
  line-height: 0.9;
}
</style>
