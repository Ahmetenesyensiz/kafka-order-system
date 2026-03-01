import { createApiClient } from './api';

const api = createApiClient('http://localhost:8083');

export const inventoryService = {
  getAllProducts: () => api.get('/api/inventory'),
  getProductByCode: (productCode) => api.get(`/api/inventory/${productCode}`),
};
