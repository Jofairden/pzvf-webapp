<!-- src/components/AdminPanel.vue -->
<template>
  <div class="admin-panel">
    <h2>Admin Panel</h2>
    <button @click="addProduct">Add Product</button>
    <ul>
      <li v-for="product in products" :key="product.id">
        {{ product.title }} - {{ product.country }} - ${{ product.price }}
        <button @click="editProduct(product)">Edit</button>
        <button @click="deleteProduct(product.id)">Delete</button>
      </li>
    </ul>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';

const products = ref([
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
]);

const addProduct = () => {
  // Implement product addition logic
  console.log('Add Product');
};

const editProduct = (product: any) => {
  // Implement product editing logic
  console.log('Edit Product:', product);
};

const deleteProduct = (id: number) => {
  products.value = products.value.filter(p => p.id !== id);
};
</script>

<style scoped>
.admin-panel {
  max-width: 800px;
  margin: 0 auto;
  padding: 24px;
  background: var(--bg);
  border: 1px solid var(--border);
  border-radius: 14px;
  box-shadow: var(--shadow);
}

ul {
  list-style-type: none;
  padding: 0;
}

li {
  margin-bottom: 10px;
}
</style>