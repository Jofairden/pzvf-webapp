<script setup lang="ts">
import {ref, onMounted} from 'vue'

import HeaderNav from './components/HeaderNav.vue'
import ProductCard from './components/ProductCard.vue'
import AuctionCard from './components/AuctionCard.vue'
import FooterBar from './components/FooterBar.vue'
import {useWebsiteMetadata} from "./composables/useWebsiteMatadata.ts";

type Stamp = {
  id: number
  title: string
  country: string
  year: number
  price: number
  image: string
}

type Auction = {
  id: number
  title: string
  endsAt: number // epoch ms
  currentBid: number
  image: string
}

const activeTab = ref<'shop' | 'auctions'>('shop')
const {websiteTitle, fetchMetadata} = useWebsiteMetadata()
onMounted(async () => {
  await fetchMetadata()
})

const stamps = ref<Stamp[]>([
  {
    id: 1,
    title: 'Penny Black',
    country: 'United Kingdom',
    year: 1840,
    price: 499.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/e/e1/PennyBlack_new.jpg/320px-PennyBlack_new.jpg',
  },
  {
    id: 2,
    title: 'Inverted Jenny',
    country: 'USA',
    year: 1918,
    price: 1200.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/2/2c/Inverted_Jenny_24c_airmail_stamp.jpg/320px-Inverted_Jenny_24c_airmail_stamp.jpg',
  },
  {
    id: 3,
    title: 'Blue Mauritius',
    country: 'Mauritius',
    year: 1847,
    price: 980.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/8/83/Mauritius_Post_Office_2d_blue.jpg/320px-Mauritius_Post_Office_2d_blue.jpg',
  },
  {
    id: 4,
    title: 'Zeppelin Airmail',
    country: 'Germany',
    year: 1931,
    price: 210.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/9/94/1931_Zeppelin_stamp.jpg/320px-1931_Zeppelin_stamp.jpg',
  },
])

const auctions = ref<Auction[]>([
  {
    id: 11,
    title: 'Swiss Helvetia 1907',
    endsAt: Date.now() + 1000 * 60 * 60 * 6 + 1000 * 45, // 6h 45s
    currentBid: 75.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/2/21/Stamp_Switzerland_1907.jpg/320px-Stamp_Switzerland_1907.jpg',
  },
  {
    id: 12,
    title: 'Japan Koban 1888',
    endsAt: Date.now() + 1000 * 60 * 12 + 1000 * 30, // 12m 30s
    currentBid: 340.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/b/bc/Japan_koban_stamp.jpg/320px-Japan_koban_stamp.jpg',
  },
  {
    id: 13,
    title: 'Canada Queen Victoria',
    endsAt: Date.now() + 1000 * 60 * 60 * 24 + 1000 * 5, // 24h 5s
    currentBid: 155.0,
    image:
        'https://upload.wikimedia.org/wikipedia/commons/thumb/3/3b/Canada_stamp_1897.jpg/320px-Canada_stamp_1897.jpg',
  },
])

const query = ref('')
const country = ref('')

const filteredStamps = () =>
    stamps.value.filter(
        (s) =>
            (!query.value || s.title.toLowerCase().includes(query.value.toLowerCase())) &&
            (!country.value || s.country === country.value)
    )
</script>

<template>
  <HeaderNav @navigate="(tab) => (activeTab = tab)"
             :active="activeTab"
             :title="websiteTitle"/>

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
        <ProductCard v-for="s in filteredStamps()" :key="s.id" :stamp="s"/>
      </div>
    </section>

    <section v-else class="panel">
      <header class="panel-header">
        <div>
          <h1>Auctions</h1>
          <p>Bid on rare and limited stamps. Live countdowns included.</p>
        </div>
      </header>

      <div class="grid">
        <AuctionCard v-for="a in auctions" :key="a.id" :auction="a"/>
      </div>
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
