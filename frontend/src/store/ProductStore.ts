// src/store/productStore.ts
import { defineStore } from 'pinia';

interface Stamp {
    id: number;
    title: string;
    country: string;
    year: number;
    price: number;
    image: string;
}

interface Auction {
    id: number;
    title: string;
    endsAt: number; // epoch ms
    currentBid: number;
    image: string;
}

export const useProductStore = defineStore('product', {
    state: () => ({
        stamps: [] as Stamp[],
        auctions: [] as Auction[]
    }),
    actions: {
        async fetchProducts() {
            try {
                const response = await fetch('http://localhost:8080/api/products/stamps');
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                const data = await response.json();
                console.log(data);
                this.stamps = data.stamps;
            } catch (error) {
                console.error('Failed to fetch products:', error);
            }
        },
        async fetchAuctions() {
            try {
                const response = await fetch('http://localhost:8080/api/products/auctions');
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                const data = await response.json();
                console.log(data);
                this.auctions = data.auctions;
            } catch (error) {
                console.error('Failed to fetch products:', error);
            }
        }
    },
    getters: {
        filteredStamps(state): (query: string, country: string) => Stamp[] {
            return (query: string, country: string) => {
                return state.stamps.filter(
                    (s) =>
                        (!query || s.title.toLowerCase().includes(query.toLowerCase())) &&
                        (!country || s.country === country)
                );
            };
        }
    }
});