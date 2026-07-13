<!-- src/components/HeaderNav.vue -->
<template>
  <nav class="header-nav">
    <ul>
      <li @click="$emit('navigate', 'shop')" :class="{ active: active === 'shop' }">Shop</li>
      <li @click="$emit('navigate', 'auctions')" :class="{ active: active === 'auctions' }">Auctions</li>
      <li @click="$emit('navigate', 'admin')" :class="{ active: active === 'admin' }">Admin</li> <!-- Add Admin tab -->
    </ul>
  </nav>
</template>

<script setup lang="ts">
defineProps<{
  active: string;
  title: string;
}>();
</script>

<style scoped>
.header-nav {
  background: var(--bg);
  padding: 10px 20px;
  border-bottom: 1px solid var(--border);
}

ul {
  list-style-type: none;
  display: flex;
  gap: 20px;
}

li {
  cursor: pointer;
  padding: 5px 10px;
  border-radius: 8px;
  transition: background-color 0.3s;
}

li.active {
  background-color: var(--active-bg);
}
</style>