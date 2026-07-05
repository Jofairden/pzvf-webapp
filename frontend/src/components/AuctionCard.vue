<script setup lang="ts">
import { onMounted, onUnmounted, ref } from 'vue'

type Auction = {
  id: number
  title: string
  endsAt: number // epoch ms
  currentBid: number
  image: string
}

const props = defineProps<{ auction: Auction }>()

const remaining = ref('')
let timer: number | undefined

const fmt = (ms: number) => {
  if (ms <= 0) return 'Ended'
  const s = Math.floor(ms / 1000)
  const d = Math.floor(s / 86400)
  const h = Math.floor((s % 86400) / 3600)
  const m = Math.floor((s % 3600) / 60)
  const ss = s % 60
  return [
    d ? `${d}d` : undefined,
    h ? `${h}h` : undefined,
    `${m}m`,
    `${ss}s`,
  ]
    .filter(Boolean)
    .join(' ')
}

const tick = () => {
  remaining.value = fmt(props.auction.endsAt - Date.now())
}

onMounted(() => {
  tick()
  timer = window.setInterval(tick, 1000)
})
onUnmounted(() => {
  if (timer) window.clearInterval(timer)
})
</script>

<template>
  <article class="card">
    <img class="thumb" :src="auction.image" :alt="auction.title" />
    <div class="meta">
      <h3>{{ auction.title }}</h3>
      <p class="sub">
        Current bid: <strong>€ {{ auction.currentBid.toFixed(2) }}</strong>
      </p>
      <div class="countdown" :class="{ danger: remaining === 'Ended' }">
        ⏳ {{ remaining }}
      </div>
      <div class="actions">
        <button class="btn ghost">Watch</button>
        <button class="btn">Place bid</button>
      </div>
    </div>
  </article>
</template>

<style scoped>
.card {
  display: grid;
  grid-template-rows: 170px 1fr;
  border: 1px solid var(--border);
  border-radius: 12px;
  overflow: hidden;
  background: var(--bg);
}
.thumb {
  width: 100%;
  height: 170px;
  object-fit: cover;
  background: #ddd;
}
.meta { padding: 12px }
h3 {
  margin: 0 0 4px 0;
  font-size: 16px;
  color: var(--text-h);
}
.sub {
  font-size: 13px;
  color: var(--text);
  margin-bottom: 8px;
}
.countdown {
  font-family: var(--mono);
  display: inline-block;
  padding: 4px 8px;
  border-radius: 6px;
  border: 1px dashed var(--accent-border);
  color: var(--text-h);
  margin-bottom: 10px;
}
.countdown.danger { border-color: #ef4444; color: #ef4444 }
.actions { display: flex; gap: 8px }
.btn {
  font: inherit;
  border: 1px solid var(--accent-border);
  background: var(--accent);
  color: white;
  border-radius: 8px;
  padding: 8px 10px;
  cursor: pointer;
}
.btn.ghost {
  background: transparent;
  color: var(--text-h);
}
</style>
