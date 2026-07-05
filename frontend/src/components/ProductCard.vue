<script setup lang="ts">
type Stamp = {
  id: number
  title: string
  country: string
  year: number
  price: number
  image: string
}

defineProps<{ stamp: Stamp }>()
</script>

<template>
  <article class="card">
    <img class="thumb" :src="stamp.image" :alt="stamp.title" />
    <div class="meta">
      <h3>{{ stamp.title }}</h3>
      <p class="sub">{{ stamp.country }} • {{ stamp.year }}</p>
      <div class="price">€ {{ stamp.price.toFixed(2) }}</div>
      <button class="btn">Add to cart</button>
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
  font-size: 12px;
  color: var(--text);
  margin-bottom: 8px;
}
.price {
  font-weight: 600;
  color: var(--text-h);
  margin-bottom: 10px;
}
.btn {
  font: inherit;
  border: 1px solid var(--accent-border);
  background: var(--accent);
  color: white;
  border-radius: 8px;
  padding: 8px 10px;
  cursor: pointer;
}
</style>
