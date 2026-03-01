# Frontend Başlatma Kılavuzu

## 🚀 Hızlı Başlangıç

```bash
cd frontend
npm run dev
```

Frontend http://localhost:5173 adresinde çalışacak.

## 📋 Gereksinimler

Backend servislerin çalışıyor olması gerekiyor:
- ✅ Order Service (http://localhost:8081)
- ✅ Notification Service (http://localhost:8082)
- ✅ Inventory Service (http://localhost:8083)

## 🎨 Özellikler

### Orders Page (/)
- Yeni sipariş oluşturma formu
- Tüm siparişlerin listesi
- Sipariş durumu (PENDING, CONFIRMED, CANCELLED)
- Refresh butonu

### Notifications Page (/notifications)
- Gönderilen bildirimlerin listesi
- Bildirim detayları (order number, customer, message)
- Zaman damgası
- Refresh butonu

### Inventory Page (/inventory)
- Ürün stok listesi
- Stok durumu renk kodlu:
  - 🟢 Yeşil: >50 (In Stock)
  - 🟡 Sarı: 20-50 (Low Stock)
  - 🔴 Kırmızı: <20 (Critical)
- Reserved quantity gösterimi
- Ürün fiyatları
- Refresh butonu

## 🎯 Kullanım

1. **Sipariş Oluştur**: Orders sayfasında formu doldur
2. **Bildirimleri Kontrol Et**: Notifications sayfasına git
3. **Stok Durumunu Gör**: Inventory sayfasında stok seviyelerini kontrol et

## 🛠️ Teknolojiler

- React 18
- Vite
- Tailwind CSS v4
- React Router DOM v6
- Axios

## 📦 Build

Production build için:
```bash
npm run build
```

Build dosyaları `dist/` klasöründe oluşturulur.
