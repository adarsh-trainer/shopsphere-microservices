import axios from 'axios';

const api = axios.create({
  baseURL: '',
  headers: {
    'Content-Type': 'application/json',
    'X-User-Id': 'demo-user'
  }
});

export const productApi = {
  getAll: (params = {}) => api.get('/api/products', { params }),
  getById: (id) => api.get(`/api/products/${id}`),
  search: (q) => api.get('/api/products/search', { params: { q } }),
  create: (payload) => api.post('/api/products', payload)
};

export const orderApi = {
  create: (payload) => api.post('/api/orders', payload),
  getAll: () => api.get('/api/orders')
};

export const cartApi = {
  get: () => api.get('/api/cart'),
  add: (item) => api.post('/api/cart', item),
  remove: (productId) => api.delete(`/api/cart/${productId}`),
  clear: () => api.delete('/api/cart')
};

export default api;