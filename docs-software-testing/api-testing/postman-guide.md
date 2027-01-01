# Hướng dẫn cài đặt và sử dụng Postman (Bộ hợp nhất 246 Requests / 39 Thư mục)

Tài liệu phục vụ thiết lập (`STH-12`) và chạy kiểm thử API (`STH-13`) cho toàn bộ dự án HBDT Software Testing.

## 1. Các file đã cấu hình sẵn

| File | Mục đích |
|---|---|
| [`docs/api/hbdt-api.postman_collection.json`](../../docs/api/hbdt-api.postman_collection.json) | Bộ Postman v2.1 hợp nhất gồm **39 thư mục / 246 request**: toàn bộ **231 API theo 33 màn hình giao diện (SCREEN)** + `Common APIs` + `SePay Integration` + `Backend Only APIs` (có body mẫu DTO, query params, link mã nguồn), bổ sung thêm `00. Health & OpenAPI`, `01. Quick Login & RBAC Smoke Tests` (`401`/`403`) và `AI Service (FastAPI Direct)` |
| [`docs/api/hbdt-local.postman_environment.json`](../../docs/api/hbdt-local.postman_environment.json) | Environment chạy **Local** (`http://localhost:8080`, AI `http://localhost:8000`, đủ 83 biến) |
| [`docs/api/hbdt-prod.postman_environment.json`](../../docs/api/hbdt-prod.postman_environment.json) | Environment chạy **Production** (`https://hbdt-backend.onrender.com`, Frontend `https://hbdt-software-testing.vercel.app`, đủ 83 biến) |

> **Quy tắc bảo mật:** Toàn bộ mật khẩu, token JWT, `sepayAuthorization`, `aiServiceSecret`, `otp` được để trống trong repo. Khi dùng trong Postman, điền vào cột **Current Value** (chỉ lưu trên máy cá nhân, không commit lên Git).

## 2. Cấu trúc 39 thư mục trong Collection

| Nhóm thư mục | Số thư mục | Số request | Công dụng |
|---|---:|---:|---|
| `00. Health & OpenAPI` | 1 | 3 | `/actuator/health`, `/v3/api-docs`, Swagger UI |
| `01. Quick Login & RBAC Smoke Tests` | 1 | 8 | Đăng nhập nhanh 3 vai trò (Owner/Admin/Employee) + 5 smoke test `401`/`403` |
| **33 thư mục SCREEN** (`Login SCREEN` ... `SeedData SCREEN`) | 33 | 183 | Đối chiếu 1-1 với từng màn hình và thao tác trên giao diện Frontend |
| `Common APIs` | 1 | 8 | Refresh token, cảnh báo tồn kho, thông báo SSE, quyền theo gói |
| `SePay Integration` | 1 | 3 | Health, webhook, IPN thanh toán SePay |
| `Backend Only APIs` | 1 | 37 | Các endpoint Backend đã triển khai nhưng Frontend chưa gọi trực tiếp |
| `AI Service (FastAPI Direct)` | 1 | 4 | Gọi trực tiếp AI Service local (`http://localhost:8000`) |
| **Tổng cộng** | **39** | **246** | |

## 3. Cách import và cấu hình (làm 1 lần)

1. Mở **Postman** -> bấm **Import** -> kéo thả cả 3 file JSON trong `docs/api/`.
2. Ở góc trên bên phải, chọn Environment:
   - **HBDT Local Development** khi chạy trên máy (`.\run-backend.bat`).
   - **HBDT Production (Render + Vercel)** khi test hệ thống đã deploy.
3. Mở icon con mắt (**Environment quick look**) -> **Edit** -> điền vào cột **Current Value**:
   - `username` / `password` (cho request `Login` ở `Login SCREEN`), và/hoặc
   - `ownerUsername`/`ownerPassword`, `adminUsername`/`adminPassword`, `employeeUsername`/`employeePassword` (cho 3 request `[Quick Login]` ở thư mục `01`).
   - `sepayAuthorization` (nếu test webhook SePay, ví dụ `Apikey <secret>`).
   - `aiServiceSecret` (nếu gọi trực tiếp AI Service local port `8000`).

## 4. Quy trình chạy kiểm thử chuẩn

> **Lưu ý quan trọng:** Không bấm **Run Collection** cho toàn bộ 39 thư mục cùng lúc vì collection có chứa thao tác xóa, điều chỉnh tồn kho và khôi phục dữ liệu ở `SeedData SCREEN`. Chỉ chạy từng request hoặc từng thư mục an toàn.

### Bước 1: Kiểm tra server đang sống
- Chạy `00. Health & OpenAPI` -> **`GET Actuator Health`**.
- Đạt yêu cầu khi trả `200 OK` và `{"status": "UP"}` *(trên Render Free có thể chờ 2 đến 4 phút nếu server đang ngủ)*.

### Bước 2: Đăng nhập lấy token tự động
- Mở `01. Quick Login & RBAC Smoke Tests`, chạy `[Quick Login]` cho Owner, Admin, Employee (hoặc chạy `Login` trong `Login SCREEN`).
- Script test tự động lưu `token`, `accessToken`, `refreshToken`, `ownerToken`, `adminToken`, `employeeToken`, `businessId`, `userId` vào Environment.

### Bước 3: Chạy smoke test phân quyền RBAC (`401`/`403`)
- Bấm dấu `...` trên thư mục `01. Quick Login & RBAC Smoke Tests` -> chọn chạy 5 request `[401]` / `[403]`.
- Toàn bộ assertion phải **PASS**.

### Bước 4: Kiểm thử từng màn hình nghiệp vụ
- Mở đúng thư mục `SCREEN` tương ứng với màn hình đang test trên web (ví dụ `Products SCREEN`, `CreateOrder SCREEN`, `Revenue SCREEN`).
- Điền ID dữ liệu thật vào biến Environment (`productId`, `orderId`, `customerId`...) và gửi từng request.

## 5. Chạy smoke test tự động qua Newman (tùy chọn)

```powershell
# Kiểm tra Health & OpenAPI trên Local
newman run docs/api/hbdt-api.postman_collection.json `
  -e docs/api/hbdt-local.postman_environment.json `
  --folder "00. Health & OpenAPI"

# Kiểm tra Health & OpenAPI trên Production (Render)
newman run docs/api/hbdt-api.postman_collection.json `
  -e docs/api/hbdt-prod.postman_environment.json `
  --folder "00. Health & OpenAPI"
```

## 6. Checklist chạy thử (`STH-13`)

| Nhóm kiểm thử | Kịch bản chính | Kết quả | Ghi chú / Bug |
|---|---|---|---|
| `00` Health & OpenAPI | `GET /actuator/health`, `GET /v3/api-docs` | Chưa chạy | |
| `01` Quick Login & RBAC | Login 3 role + 5 smoke test `401`/`403` | Chưa chạy | |
| `Login` / `Register` / `Home` SCREEN | Đăng nhập, đăng ký, OTP, bảng giá public | Chưa chạy | |
| `Products` / `Inventory` / `StockImport` SCREEN | CRUD sản phẩm, bảng giá, nhập kho, điều chỉnh tồn | Chưa chạy | |
| `CreateOrder` / `OrderHistory` / `Customers` SCREEN | Tạo đơn POS, công nợ, thanh toán, hủy đơn | Chưa chạy | |
| `Revenue` / `FinancialReports` SCREEN | Sổ S1/S2/S4, biểu đồ, duyệt báo cáo | Chưa chạy | |
| `Owner` / `Employees` / `Admin` / `Manager` SCREEN | Hồ sơ, nhân viên, tính năng, coupon, hỗ trợ | Chưa chạy | |
| `SePay Integration` & `AI Service` | Webhook health, parse-order, FastAPI `/health` | Chưa chạy | |
