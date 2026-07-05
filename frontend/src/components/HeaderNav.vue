<script setup lang="ts">

const props = defineProps<{
  active: 'shop' | 'auctions',
  title: string
}>()

const emit = defineEmits<{
  (e: 'navigate', tab: 'shop' | 'auctions'): void
}>()

const go = (tab: 'shop' | 'auctions') => emit('navigate', tab)
</script>

<template>
  <nav class="topbar">
    <div class="brand">
      <span class="logo">📮</span>
      <strong>{{ props.title || 'Postzegelhandel H. Zondervan Friesland' }}</strong>
    </div>
    <ul class="tabs">
      <li>
        <button :class="{ active: props.active === 'shop' }" @click="go('shop')">Shop</button>
      </li>
      <li>
        <button :class="{ active: props.active === 'auctions' }" @click="go('auctions')">
          Auctions
        </button>
      </li>
    </ul>
  </nav>
</template>

<style scoped>
.topbar {
  position: sticky;
  top: 0;
  z-index: 10;
  backdrop-filter: blur(8px);
  background: color-mix(in oklch, var(--bg) 80%, transparent);
  border-bottom: 1px solid var(--border);
}
.brand {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 12px 20px;
  font-size: 18px;
}
.logo { font-size: 20px }
.tabs {
  display: flex;
  list-style: none;
  gap: 6px;
  margin: 0;
  padding: 0 12px 12px 12px;
}
.tabs button {
  font: inherit;
  color: var(--text-h);
  background: var(--code-bg);
  border: 1px solid var(--border);
  padding: 8px 14px;
  border-radius: 999px;
  cursor: pointer;
}
.tabs button.active {
  color: var(--bg);
  background: var(--accent);
  border-color: var(--accent-border);
}
</style>
