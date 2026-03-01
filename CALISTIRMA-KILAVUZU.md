# Kafka Order System - Çalıştırma Kılavuzu

## 🚀 Servisleri Başlatma

### 1. Docker Servisleri (Kafka, Zookeeper, SQL Server)
```bash
docker-compose up -d
```

### 2. Order Service (Port 8081)
Yeni terminal aç:
```bash
cd order-service
./mvnw spring-boot:run
```

**Beklenen Log:**
```
Started OrderServiceApplication in X seconds
```

### 3. Notification Service (Port 8082)
Yeni terminal aç:
```bash
cd notification-service
./mvnw spring-boot:run
```

**Beklenen Log - ÖNEMLİ:**
```
partitions assigned: [order-placed-0, order-placed-1, order-placed-2]
```
Bu satırı görürsen Kafka'ya bağlandı demektir! ✅

### 4. Inventory Service (Port 8083)
Yeni terminal aç:
```bash
cd inventory-service
./mvnw spring-boot:run
```

**Beklenen Log - ÖNEMLİ:**
```
partitions assigned: [order-placed-0, order-placed-1, order-placed-2]
Sample product data initialized successfully. Total products: 5
```

## 🧪 Test Etme

### Manuel Test (Swagger UI)
1. http://localhost:8081/swagger-ui.html - Order Service
2. http://localhost:8082/swagger-ui.html - Notification Service
3. http://localhost:8083/swagger-ui.html - Inventory Service

### Otomatik Test Script
```powershell
.\test-order-flow.ps1
```

### Manuel cURL Test
```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "Ahmet Enes",
    "customerEmail": "ahmet@example.com",
    "productName": "Dell XPS 15 Laptop",
    "productCode": "LAPTOP-001",
    "quantity": 2,
    "price": 1299.99
  }'
```

## 🔍 Sorun Giderme

### Notification/Inventory servisleri mesaj almıyor?

1. **Kafka bağlantısını kontrol et:**
   - Terminal loglarında `"partitions assigned"` satırını ara
   - Yoksa Kafka'ya bağlanamamış demektir

2. **Kafka topic'i kontrol et:**
   ```bash
   docker exec -it kafka kafka-topics --bootstrap-server localhost:9092 --list
   ```
   `order-placed` topic'i olmalı

3. **Consumer group'ları kontrol et:**
   ```bash
   docker exec -it kafka kafka-consumer-groups --bootstrap-server localhost:9092 --list
   ```
   `notification-group` ve `inventory-group` olmalı

4. **Mesajları manuel consume et:**
   ```bash
   docker exec -it kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic order-placed --from-beginning
   ```

### Hata Mesajları

**"Connection refused"**
- Kafka çalışmıyor olabilir: `docker-compose up -d`

**"Topic not found"**
- Order service'i en az 1 kez başlat (topic'i otomatik oluşturur)

**"Deserialization error"**
- Producer ve consumer serializer/deserializer uyumsuz
- Şu an StringSerializer/StringDeserializer kullanıyoruz ✅

## 📊 Beklenen Akış

1. **Sipariş Oluştur** → Order Service
2. **Kafka'ya Gönder** → order-placed topic
3. **Notification Consumer** → Email gönder (simüle)
4. **Inventory Consumer** → Stok düş
5. **Kontrol Et:**
   - GET http://localhost:8082/api/notifications
   - GET http://localhost:8083/api/inventory/LAPTOP-001

## 🎯 Başarı Kriterleri

✅ Order service çalışıyor (8081)
✅ Notification service çalışıyor (8082)
✅ Inventory service çalışıyor (8083)
✅ Kafka'ya bağlantı var ("partitions assigned" logu)
✅ Sipariş oluşturulunca notification kaydediliyor
✅ Sipariş oluşturulunca stok düşüyor

## 🐛 Debug Modu

Eğer hala sorun varsa, application.properties'de logging seviyesi DEBUG'a ayarlı:
```properties
logging.level.org.springframework.kafka=DEBUG
logging.level.org.apache.kafka=DEBUG
```

Bu sayede tüm Kafka iletişimini görebilirsin.
