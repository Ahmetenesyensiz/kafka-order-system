# 🚀 Kafka Order System - Event-Driven Microservices

A production-ready event-driven microservices architecture built with Apache Kafka, demonstrating real-world e-commerce order processing patterns.

## 🏗️ Architecture

```
[React Dashboard]
        ↓
[Order Service :8081] ──→ Kafka Topic (order-placed) ──→ [Notification Service :8082]
                                                      ──→ [Inventory Service :8083]
```

## 🛠️ Tech Stack

**Backend:**
- Java 17 + Spring Boot 4.0.3
- Apache Kafka (Event Streaming)
- Spring Data JPA + Hibernate
- Microsoft SQL Server
- Docker + Docker Compose
- Swagger / OpenAPI 3.0
- Spring Actuator

**Frontend:**
- React 18 + Vite
- Tailwind CSS v4
- React Router v6
- Axios

## ✨ Features

- 📦 **Order Service**: REST API for order management, publishes events to Kafka
- 🔔 **Notification Service**: Consumes order events, sends email notifications (simulated)
- 📊 **Inventory Service**: Consumes order events, automatically reduces stock
- 🎯 Real-time event processing with Apache Kafka
- 🖥️ React dashboard for monitoring orders, notifications and inventory
- 🐳 Docker Compose for Kafka, Zookeeper and Kafka UI

## 📡 Services & Ports

| Service | Port | Description |
|---------|------|-------------|
| Order Service | 8081 | Order management + Kafka producer |
| Notification Service | 8082 | Kafka consumer + notification tracking |
| Inventory Service | 8083 | Kafka consumer + stock management |
| Kafka UI | 8090 | Kafka monitoring dashboard |
| React Frontend | 5173 | Web dashboard |

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Docker Desktop
- Node.js 18+
- Microsoft SQL Server

### 1. Start Infrastructure

```bash
docker-compose up -d
```

This starts: Kafka, Zookeeper, Kafka UI

### 2. Create Databases (SQL Server)

```sql
CREATE DATABASE orderdb;
CREATE DATABASE inventorydb;

USE orderdb;
CREATE LOGIN order_user WITH PASSWORD = 'CHANGE_ME_STRONG_PASSWORD';
CREATE USER order_user FOR LOGIN order_user;
ALTER ROLE db_owner ADD MEMBER order_user;

USE inventorydb;
CREATE LOGIN inventory_user WITH PASSWORD = 'CHANGE_ME_STRONG_PASSWORD';
CREATE USER inventory_user FOR LOGIN inventory_user;
ALTER ROLE db_owner ADD MEMBER inventory_user;
```

### 3. Start Services (3 separate terminals)

**Terminal 1 - Order Service:**
```bash
cd order-service
./mvnw spring-boot:run
```

**Terminal 2 - Notification Service:**
```bash
cd notification-service
./mvnw spring-boot:run
```

**Terminal 3 - Inventory Service:**
```bash
cd inventory-service
./mvnw spring-boot:run
```

### 4. Start Frontend

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173 in your browser.

## 📖 API Documentation

| Service | Swagger URL |
|---------|-------------|
| Order Service | http://localhost:8081/swagger-ui.html |
| Notification Service | http://localhost:8082/swagger-ui.html |
| Inventory Service | http://localhost:8083/swagger-ui.html |

## 🔄 Event Flow

1. Client sends `POST /api/orders` to Order Service
2. Order Service saves order to SQL Server
3. Order Service publishes `OrderPlacedEvent` to Kafka topic "order-placed"
4. Notification Service consumes event → saves notification record
5. Inventory Service consumes event → reduces product stock

## 📊 Kafka Topics

| Topic | Producer | Consumers |
|-------|----------|-----------|
| order-placed | order-service | notification-service, inventory-service |

## 🎯 Sample Products (Pre-loaded in Inventory)

- **LAPTOP-001**: Dell XPS 15 Laptop ($1299.99)
- **PHONE-001**: iPhone 15 Pro ($999.99)
- **TABLET-001**: iPad Air ($599.99)
- **HEADPHONE-001**: Sony WH-1000XM5 ($349.99)
- **KEYBOARD-001**: Logitech MX Keys ($99.99)

## 📸 Screenshots

### Orders Page
Create and manage orders with real-time status updates.

### Notifications Page
View all order notifications sent to customers.

### Inventory Page
Monitor product stock levels with color-coded indicators:
- 🟢 Green: >50 (In Stock)
- 🟡 Yellow: 20-50 (Low Stock)
- 🔴 Red: <20 (Critical)

## 🧪 Testing

### Create a Test Order

```bash
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "customerEmail": "john@example.com",
    "productName": "Dell XPS 15 Laptop",
    "productCode": "LAPTOP-001",
    "quantity": 2,
    "price": 1299.99
  }'
```

### Check Notifications

```bash
curl http://localhost:8082/api/notifications
```

### Check Inventory

```bash
curl http://localhost:8083/api/inventory/LAPTOP-001
```

## 🐳 Docker Services

```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f kafka

# Stop all services
docker-compose down

# Access Kafka UI
http://localhost:8090
```

## 📁 Project Structure

```
kafka-order-system/
├── order-service/          # Order management microservice
├── notification-service/   # Notification microservice
├── inventory-service/      # Inventory management microservice
├── frontend/               # React dashboard
├── docker-compose.yml      # Infrastructure setup
└── README.md
```

## 🔧 Configuration

### Order Service (application.properties)
```properties
server.port=8081
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=orderdb
spring.kafka.bootstrap-servers=localhost:9092
```

### Notification Service (application.properties)
```properties
server.port=8082
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=notification-group
```

### Inventory Service (application.properties)
```properties
server.port=8083
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=inventorydb
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=inventory-group
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is licensed under the MIT License.

## 👨‍💻 Author

**Ahmet Enes Yensiz**

## 🙏 Acknowledgments

- Spring Boot Team
- Apache Kafka Community
- React Team
- Tailwind CSS Team

---

⭐ If you found this project helpful, please give it a star!
