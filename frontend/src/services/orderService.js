import { createApiClient } from './api';

const api = createApiClient('http://localhost:8081');

export const orderService = {
  getAllOrders: () => api.get('/api/orders'),
  createOrder: (orderData) => api.post('/api/orders', orderData),
  getOrderByNumber: (orderNumber) => api.get(`/api/orders/${orderNumber}`),
};
