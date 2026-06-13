import { create } from 'zustand';
import { cartApi } from '../services/api';

const useCartStore = create((set, get) => ({
  items: [],
  loading: false,

  loadCart: async () => {
    set({ loading: true });
    try {
      const res = await cartApi.get();
      set({ items: res.data || [], loading: false });
    } catch (error) {
      console.error('Failed to load cart', error);
      set({ loading: false });
    }
  },

  addToCart: async (product) => {
    const payload = {
      productId: product.id,
      productName: product.name,
      quantity: 1,
      unitPrice: product.price,
      imageUrl: product.imageUrl || ''
    };
    const res = await cartApi.add(payload);
    set({ items: res.data || [] });
  },

  removeFromCart: async (productId) => {
    const res = await cartApi.remove(productId);
    set({ items: res.data || [] });
  },

  clearCart: async () => {
    await cartApi.clear();
    set({ items: [] });
  },

  total: () => get().items.reduce((sum, item) => sum + Number(item.unitPrice) * item.quantity, 0)
}));

export default useCartStore;
