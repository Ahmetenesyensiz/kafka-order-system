import { createApiClient } from './api';

const api = createApiClient('http://localhost:8082');

export const notificationService = {
  getAllNotifications: () => api.get('/api/notifications'),
};
