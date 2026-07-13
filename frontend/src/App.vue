<script setup lang="ts">
import {ref, onMounted, computed} from 'vue'

import HeaderNav from './components/HeaderNav.vue'
import ProductCard from './components/ProductCard.vue'
import AuctionCard from './components/AuctionCard.vue'
import FooterBar from './components/FooterBar.vue'
import {useWebsiteMetadata} from "./composables/useWebsiteMatadata.ts";
import AdminPanel from "./components/AdminPanel.vue";
import {useProductStore} from "./store/ProductStore.ts";

const activeTab = ref<'shop' | 'auctions' | 'admin'>('shop'); // Add 'admin' tab
const {websiteTitle, fetchMetadata} = useWebsiteMetadata()

const productStore = useProductStore();

const query = ref('')
const country = ref('')

onMounted(async () => {
  await fetchMetadata();
  await productStore.fetchProducts();
  await productStore.fetchAuctions();
});

const filteredStamps = computed(() =>
    productStore.filteredStamps(query.value, country.value)
);
</script>

<template>
  <HeaderNav @navigate="(tab) => (activeTab = tab)" :active="activeTab" :title="websiteTitle"/>

  <main class="container">
    <section v-if="activeTab === 'shop'" class="panel">
      <header class="panel-header">
        <div>
          <h1>Stamp Shop</h1>
          <p>Browse collectible stamps from around the world.</p>
        </div>
        <div class="filters">
          <input v-model="query" type="search" placeholder="Search stamps..."/>
          <select v-model="country">
            <option value="">All countries</option>
            <option>United Kingdom</option>
            <option>USA</option>
            <option>Mauritius</option>
            <option>Germany</option>
          </select>
        </div>
      </header>

      <div class="grid">
        <ProductCard v-for="s in filteredStamps" :key="s.id" :stamp="s"/>
      </div>
    </section>

    <section v-else-if="activeTab === 'auctions'" class="panel">
      <header class="panel-header">
        <div>
          <h1>Auctions</h1>
          <p>Bid on rare and limited stamps. Live countdowns included.</p>
        </div>
      </header>

      <div class="grid">
        <AuctionCard v-for="a in productStore.auctions" :key="a.id" :auction="a"/>
      </div>
    </section>

    <section v-else-if="activeTab === 'admin'" class="panel">
      <AdminPanel/>
    </section>
  </main>

  <FooterBar/>
</template>

<style scoped>
.container {
  max-width: 1100px;
  margin: 0 auto;
  padding: 24px 20px 60px;
}

.panel {
  background: var(--bg);
  border: 1px solid var(--border);
  border-radius: 14px;
  box-shadow: var(--shadow);
}

.panel-header {
  padding: 20px 20px 0;
  display: flex;
  gap: 16px;
  align-items: end;
  justify-content: space-between;
  flex-wrap: wrap;
}

.filters {
  display: flex;
  gap: 10px;
}

input[type='search'],
select {
  font: inherit;
  color: var(--text-h);
  background: var(--code-bg);
  border: 1px solid var(--border);
  border-radius: 8px;
  padding: 8px 10px;
}

.grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 16px;
  padding: 20px;
}

@media (max-width: 1024px) {
  .grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 640px) {
  .grid {
    grid-template-columns: 1fr;
  }
}
</style>
