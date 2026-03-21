# Lab02 - Design Patterns

**Sinh viên:** Trần Long Vũ - 22717471

## Tổng quan

Lab này minh họa 6 Design Patterns phổ biến được tích hợp với Spring Boot:

1. **Singleton Pattern** - LoggerService
2. **Factory Method Pattern** - Payment Processor
3. **Abstract Factory Pattern** - Notification System
4. **State Pattern** - Quản lý trạng thái đơn hàng/sản phẩm/thanh toán
5. **Strategy Pattern** - Hoán đổi thuật toán giao hàng/thanh toán/tính thuế
6. **Decorator Pattern** - Gắn thêm hành vi xử lý đơn hàng/thanh toán/thuế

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

### Diagram

![Singleton Diagram](bai01_logger_service-singleton/diagram/logger_service-singleton.png)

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

### Diagram

![Factory Method Diagram](bai01_payment_factory-method/diagram/payment_factory-method.png)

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

### Diagram

![Abstract Factory Diagram](bai01_notification_factory-abstract/diagram/notification_factory-abstract.png)

---

## 4. State + Strategy + Decorator - Order Management System

### Project: `order_management_system`

### Mô tả

Hệ thống đơn hàng áp dụng đồng thời 3 pattern để tách biệt trách nhiệm:

- **State**: quản lý vòng đời đơn hàng
- **Strategy**: chọn phương thức giao hàng linh hoạt
- **Decorator**: bổ sung kiểm tra dữ liệu và logging khi xử lý đơn

### State Pattern (Order)

- `OrderContext` khởi tạo với state mặc định `NewOrderState`
- Luồng demo trong `main`:
  - `NewOrderState` -> in "Mới tạo: Kiểm tra thông tin đơn hàng" -> chuyển `ProcessingState`
  - `ProcessingState` -> in "Đang xử lý: Đóng gói và vận chuyển" -> chuyển `DeliveredState`
  - `DeliveredState` -> in "Đã giao: Giao hàng thành công"

### Strategy Pattern (Shipping)

- `ShippingContext` nhận `ShippingStrategy`
- Có 2 chiến lược:
  - `StandardShipping` -> "Giao hàng tiêu chuẩn"
  - `ExpressShipping` -> "Giao hàng nhanh"
- Trong demo đang chọn `ExpressShipping`

### Decorator Pattern (Order Service)

- Thành phần gốc: `BasicOrderService`
- Decorator trừu tượng: `OrderDecorator`
- Decorator cụ thể:
  - `ValidationDecorator` -> "Kiểm tra dữ liệu đơn hàng"
  - `LoggingDecorator` -> "Log: Bắt đầu xử lý đơn hàng"
- Chuỗi đang dùng:
  - `LoggingDecorator(ValidationDecorator(BasicOrderService))`

### Cách chạy

```bash
cd order_management_system
mvn spring-boot:run
```

### Diagram

![Order State Diagram](bai02_order_management_system/diagram/order_management-state.png)

![Order Strategy Diagram](bai02_order_management_system/diagram/order_management-strategy.png)

![Order Decorator Diagram](bai02_order_management_system/diagram/order_management-decorator.png)

---

## 5. State + Strategy + Decorator - Payment System

### Project: `payment_system`

### Mô tả

Hệ thống thanh toán dùng 3 pattern để mô hình hóa trạng thái thanh toán, phương thức thanh toán, và các lớp xử lý giá trị tiền cuối cùng.

### State Pattern (Payment)

- `PaymentContext` khởi tạo state `PendingState`
- Luồng demo:
  - Lần `process()` đầu: "Thanh toán đang chờ xử lý..." -> chuyển `CompletedState`
  - Lần `process()` sau: "Thanh toán thành công!"
- Có thêm `FailedState` để mở rộng các nhánh xử lý thất bại

### Strategy Pattern (Payment Method)

- Interface `PaymentStrategy` với 2 triển khai:
  - `CreditCardPayment`
  - `PaypalPayment`
- `PaymentMethodContext` cho phép set chiến lược theo runtime

### Decorator Pattern (Amount Processing)

- Thành phần gốc: `BasePayment` (giữ nguyên amount)
- Decorator:
  - `DiscountDecorator` -> giảm 10%
  - `FeeDecorator` -> cộng phí xử lý 5%
- Chuỗi đang dùng:
  - `FeeDecorator(DiscountDecorator(BasePayment))`
- Ví dụ amount = 100:
  - Sau giảm giá: 90
  - Sau phí xử lý: 94.5

### Cách chạy

```bash
cd payment_system
mvn spring-boot:run
```

### Diagram

![Payment State Diagram](bai02_payment_system/diagram/payment_system-state.png)

![Payment Strategy Diagram](bai02_payment_system/diagram/payment_system-strategy.png)

![Payment Decorator Diagram](bai02_payment_system/diagram/payment_system-decorator.png)

### Lưu ý theo code hiện tại

Trong `PaymentMethodContext.execute(double amount)`, điều kiện kiểm tra `null` đang bị đảo logic, nên khi đã set strategy thì vẫn in "Chưa chọn phương thức thanh toán!" và return sớm. Phần này không ảnh hưởng mục tiêu minh họa pattern, nhưng nên sửa nếu muốn demo strategy chạy đúng output.

---

## 6. State + Strategy + Decorator - Tax Calculation System

### Project: `tax_calculation_system`

### Mô tả

Hệ thống tính thuế mô phỏng nhiều cách cộng thuế dựa trên loại sản phẩm, chiến lược thuế, và lớp decorator cộng dồn thuế.

### State Pattern (Product Tax State)

- `ProductContext` nhận `ProductState` theo loại sản phẩm
- Các state:
  - `EssentialProductState` -> in "Sản phẩm thiết yếu (miễn thuế)", giá \* 0.95
  - `NormalProductState` -> in "Sản phẩm thường", giá giữ nguyên
  - `LuxuryProductState` -> in "Sản phẩm xa xỉ (thuế 10%)", giá \* 1.1
- Demo đang set `LuxuryProductState`

### Strategy Pattern (Tax Strategy)

- `TaxContext` nhận `TaxStrategy`
- Các strategy:
  - `VATStrategy` -> +10%
  - `ConsumptionTaxStrategy` -> +5%
  - `NoTaxStrategy` -> không đổi giá
- Demo đang chọn `VATStrategy`

### Decorator Pattern (Tax Layering)

- Thành phần gốc: `BasePrice`
- Decorator:
  - `VATDecorator` -> +10%
  - `LuxuryTaxDecorator` -> +20%
- Chuỗi đang dùng:
  - `LuxuryTaxDecorator(VATDecorator(BasePrice))`

### Cách chạy

```bash
cd tax_calculation_system
mvn spring-boot:run
```

### Diagram

![Tax State Diagram](bai02_tax_calculation_system/diagram/tax_calculation_system-state.png)

![Tax Strategy Diagram](bai02_tax_calculation_system/diagram/tax_calculation_system-strategy.png)

![Tax Decorator Diagram](bai02_tax_calculation_system/diagram/tax_calculation_system-decorator.png)

---

## So sánh 6 Patterns

| Pattern              | Mục đích                                                   | Ví dụ trong Lab                                          | Ưu điểm                                 |
| -------------------- | ---------------------------------------------------------- | -------------------------------------------------------- | --------------------------------------- |
| **Singleton**        | Đảm bảo chỉ có 1 instance duy nhất                         | `LoggerService` chia sẻ giữa nhiều controller            | Tiết kiệm bộ nhớ, chia sẻ trạng thái    |
| **Factory Method**   | Tạo object mà không chỉ định class cụ thể                  | `PaymentFactory` tạo processor theo type                 | Dễ mở rộng, tuân thủ Open/Closed        |
| **Abstract Factory** | Tạo "họ sản phẩm" liên quan mà không chỉ định class cụ thể | `NotificationFactory` tạo Email+SMS+Push theo môi trường | Đổi môi trường dễ dàng, tách biệt logic |
| **State**            | Thay đổi hành vi theo trạng thái nội tại                   | `OrderContext`, `PaymentContext`, `ProductContext`       | Quản lý vòng đời rõ ràng, dễ mở rộng    |
| **Strategy**         | Hoán đổi thuật toán tại runtime                            | Shipping, Payment method, Tax calculation                | Linh hoạt, giảm if/else phức tạp        |
| **Decorator**        | Gắn thêm hành vi động quanh đối tượng gốc                  | Order decorators, Payment decorators, Tax decorators     | Mở rộng chức năng không sửa lớp gốc     |

---

## Công nghệ sử dụng

- **Java 17+**
- **Spring Boot 3.x**
- **Maven**
- **Spring IoC Container** (Dependency Injection)
- **Spring Profiles** (Abstract Factory)
- **GoF Design Patterns**: Singleton, Factory Method, Abstract Factory, State, Strategy, Decorator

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

### 4. Order Management (State + Strategy + Decorator)

```bash
cd order_management_system
mvn spring-boot:run

# Xem log console để theo dõi demo 3 pattern
```

### 5. Payment System (State + Strategy + Decorator)

```bash
cd payment_system
mvn spring-boot:run

# Xem log console để theo dõi chuyển trạng thái và xử lý amount
```

### 6. Tax Calculation System (State + Strategy + Decorator)

```bash
cd tax_calculation_system
mvn spring-boot:run

# Xem log console để theo dõi các lớp thuế được áp dụng
```

---

## Kết luận

Lab hiện tại bao phủ 6 pattern cốt lõi của GoF và cho thấy cách kết hợp với Spring Boot:

1. **Singleton**: Bean mặc định được Spring quản lý theo scope singleton
2. **Factory Method**: Tạo đúng processor theo type thanh toán
3. **Abstract Factory**: Chuyển họ sản phẩm theo môi trường bằng profile
4. **State**: Chuyển hành vi theo trạng thái vòng đời đối tượng
5. **Strategy**: Chọn thuật toán linh hoạt tại runtime
6. **Decorator**: Cộng dồn hành vi/tính năng theo lớp bao bọc

Tổng thể, dự án đã thể hiện tốt tư duy tách biệt trách nhiệm, dễ mở rộng, dễ bảo trì, và bám sát nguyên lý SOLID.
