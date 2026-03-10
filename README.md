# Lab02 - Design Patterns

**Sinh viên:** Trần Long Vũ - 22717471

## Tổng quan

Lab này minh họa 3 Design Patterns phổ biến được tích hợp với Spring Boot:

1. **Singleton Pattern** - LoggerService
2. **Factory Method Pattern** - Payment Processor
3. **Abstract Factory Pattern** - Notification System

---

## 1. Singleton Pattern - Logger Service

### Project: `logger_service-singleton`

### Mô tả

Trong Spring Boot, mọi bean được quản lý bởi IoC Container mặc định là **Singleton**. Ví dụ này xây dựng một `LoggerService` được inject vào nhiều controller khác nhau, chứng minh rằng Spring đảm bảo chỉ tạo ra **một instance duy nhất**.

### Cấu trúc

```
LoggerService.java (@Service)
├── logCount: int (đếm số lần log)
├── log(String message): void
└── getLogCount(): int

OrderController.java (@RestController)
└── GET /order/place → gọi loggerService.log()

UserController.java (@RestController)
└── GET /user/login → gọi loggerService.log()

LoggerController.java (@RestController)
└── GET /logger/count → trả về logCount
```

### Điểm chính

- `LoggerService` được đánh dấu `@Service` → Spring tự động quản lý là Singleton
- Constructor in ra `hashCode()` để theo dõi instance
- Cả `OrderController` và `UserController` inject cùng một instance qua **constructor injection**
- Field `logCount` được chia sẻ giữa tất cả các nơi sử dụng

### Cách test

```bash
# Bước 1: Đặt order
GET http://localhost:8080/order/place
→ Response: "Order placed"

# Bước 2: Login user
GET http://localhost:8080/user/login
→ Response: "User logged in"

# Bước 3: Kiểm tra count
GET http://localhost:8080/logger/count
→ Response: 2
```

**Kết luận:** Nếu count = 2, chứng tỏ cả hai controller dùng **cùng một LoggerService instance** (Singleton).

---

## 2. Factory Method Pattern - Payment Processor

### Project: `payment_factory-method`

### Mô tả

Ứng dụng thương mại điện tử hỗ trợ nhiều phương thức thanh toán: **VNPay, MoMo, BankTransfer**. Dùng **Factory Method** trong Spring để tạo `PaymentProcessor` tương ứng theo loại thanh toán client gửi lên.

### Cấu trúc

```
PaymentProcessor (Interface)
├── process(double amount): String
└── getType(): String

Concrete Processors:
├── VNPayProcessor → "VNPay: Processed [amount] VND via QR Code"
├── MoMoProcessor → "MoMo: Processed [amount] VND via wallet"
└── BankTransferProcessor → "Bank Transfer: Processed [amount] VND"

PaymentFactory (Abstract Creator)
├── createProcessor(): PaymentProcessor (abstract)
└── supports(): String (abstract)

Concrete Factories (@Component):
├── VNPayFactory → supports() = "VNPAY"
├── MoMoFactory → supports() = "MOMO"
└── BankTransferFactory → supports() = "BANK"

PaymentService (@Service)
├── Inject List<PaymentFactory> (Spring tự động inject tất cả factories)
└── pay(String type, double amount): String
```

### Điểm chính

- **Factory Method Pattern**: Mỗi `PaymentFactory` định nghĩa cách tạo một loại `PaymentProcessor`
- Spring inject `List<PaymentFactory>` → tự động thu thập **TẤT CẢ** các bean có type `PaymentFactory`
- **Open/Closed Principle**: Thêm payment mới (ví dụ: ZaloPay) chỉ cần tạo class mới, không sửa `PaymentService`

### Cách test

```bash
# Test VNPay
POST http://localhost:8080/pay?type=VNPAY&amount=150000
→ Response: "VNPay: Processed 150000.0 VND via QR Code"

# Test MoMo
POST http://localhost:8080/pay?type=MOMO&amount=50000
→ Response: "MoMo: Processed 50000.0 VND via wallet"

# Test Bank Transfer
POST http://localhost:8080/pay?type=BANK&amount=1000000
→ Response: "Bank Transfer: Processed 1000000.0 VND"

# Test unsupported type
POST http://localhost:8080/pay?type=ZALO&amount=100000
→ Response: 400 Bad Request (hoặc exception message)
```

---

## 3. Abstract Factory Pattern - Notification System

### Project: `notification_factory-abstract`

### Mô tả

Ứng dụng cần gửi thông báo qua hai môi trường:

- **Production**: Email thật + SMS thật + Push thật
- **Development**: Email giả + SMS giả + Push giả (dùng để test)

Dùng **Abstract Factory** kết hợp Spring `@Profile` để chuyển đổi môi trường **mà không cần sửa logic nghiệp vụ**.

### Cấu trúc

```
Product Interfaces:
├── EmailSender
├── SmsSender
└── PushSender

Production Implementations (thư mục prod/):
├── RealEmailSender → "[PROD EMAIL] Sending to..."
├── RealSmsSender → "[PROD SMS] Sending to..."
└── RealPushSender → "[PROD PUSH] Pushing to..."

Development Implementations (thư mục dev/):
├── FakeEmailSender → "[DEV EMAIL] (fake) to..."
├── FakeSmsSender → "[DEV SMS] (fake) to..."
└── FakePushSender → "[DEV PUSH] (fake) to..."

NotificationFactory (Interface)
├── createEmailSender(): EmailSender
├── createSmsSender(): SmsSender
└── createPushSender(): PushSender

Concrete Factories:
├── ProdNotificationFactory (@Component @Profile("prod"))
│   → tạo Real* implementations
└── DevNotificationFactory (@Component @Profile("dev"))
    → tạo Fake* implementations

NotificationService (@Service)
├── Inject NotificationFactory (Spring inject đúng factory theo profile)
└── sendAll(...): void → tạo sender từ factory, gọi send/push
```

### Điểm chính

- **Abstract Factory Pattern**: `NotificationFactory` định nghĩa "họ sản phẩm" (Email, SMS, Push)
- **Spring @Profile**: Chuyển môi trường bằng cấu hình, không cần sửa code
- `NotificationService` **không biết** đang dùng Prod hay Dev → Loose coupling
- Đổi profile → Spring inject đúng factory tương ứng

### Cấu hình profile

```properties
# application.properties
# Chạy dev:  spring.profiles.active=dev
# Chạy prod: spring.profiles.active=prod
spring.profiles.active=dev
```

### Cách test

**Môi trường Development:**

```bash
# Đảm bảo spring.profiles.active=dev
POST http://localhost:8080/notify?email=test@gmail.com&phone=0912345678&device=abc123&message=Hello

Response:
Notifications sent successfully!

Console output:
[DEV EMAIL] (fake) to test@gmail.com: Hello
[DEV SMS] (fake) to 0912345678: Hello
[DEV PUSH] (fake) to abc123: Hello
```

**Môi trường Production:**

```bash
# Đổi spring.profiles.active=prod, restart app
POST http://localhost:8080/notify?email=test@gmail.com&phone=0912345678&device=abc123&message=Hello

Console output:
[PROD EMAIL] Sending to test@gmail.com: Hello
[PROD SMS] Sending to 0912345678: Hello
[PROD PUSH] Pushing to abc123: Hello
```

**Kết luận:** Toàn bộ logic nghiệp vụ không thay đổi, chỉ cần đổi profile. Đây là sức mạnh của **Abstract Factory + Dependency Injection**.

---

## So sánh 3 Patterns

| Pattern              | Mục đích                                                   | Ví dụ trong Lab                                          | Ưu điểm                                 |
| -------------------- | ---------------------------------------------------------- | -------------------------------------------------------- | --------------------------------------- |
| **Singleton**        | Đảm bảo chỉ có 1 instance duy nhất                         | `LoggerService` chia sẻ giữa nhiều controller            | Tiết kiệm bộ nhớ, chia sẻ trạng thái    |
| **Factory Method**   | Tạo object mà không chỉ định class cụ thể                  | `PaymentFactory` tạo processor theo type                 | Dễ mở rộng, tuân thủ Open/Closed        |
| **Abstract Factory** | Tạo "họ sản phẩm" liên quan mà không chỉ định class cụ thể | `NotificationFactory` tạo Email+SMS+Push theo môi trường | Đổi môi trường dễ dàng, tách biệt logic |

---

## Công nghệ sử dụng

- **Java 17+**
- **Spring Boot 3.x**
- **Maven**
- **Spring IoC Container** (Dependency Injection)
- **Spring Profiles** (Abstract Factory)

---

## Cách chạy

### 1. Logger Service (Singleton)

```bash
cd logger_service-singleton
mvn spring-boot:run

# Test endpoints
curl http://localhost:8080/order/place
curl http://localhost:8080/user/login
curl http://localhost:8080/logger/count
```

### 2. Payment Service (Factory Method)

```bash
cd payment_factory-method
mvn spring-boot:run

# Test endpoints
curl -X POST "http://localhost:8080/pay?type=VNPAY&amount=150000"
curl -X POST "http://localhost:8080/pay?type=MOMO&amount=50000"
```

### 3. Notification Service (Abstract Factory)

```bash
cd notification_factory-abstract
mvn spring-boot:run

# Test với profile dev (default)
curl -X POST "http://localhost:8080/notify?email=test@gmail.com&phone=0912345678&device=abc123&message=Hello"

# Đổi sang profile prod: Sửa application.properties → spring.profiles.active=prod, restart
```
