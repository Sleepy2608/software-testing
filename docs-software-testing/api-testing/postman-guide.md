# Hướng dẫn cài đặt và sử dụng Postman (Full API Collection)

Tài liệu phục vụ thiết lập và kiểm thử API cho toàn bộ monorepo HBDT Software Testing (**51 Spring Boot Controllers + Actuator/OpenAPI + FastAPI AI Service + RBAC Smoke Tests**).

## 1. Các file đã cấu hình sẵn

| File | Mục đích |
|---|---|
| [`docs/api/hbdt-api.postman_collection.json`](../../docs/api/hbdt-api.postman_collection.json) | Collection Postman v2.1 gồm **12 thư mục / 247 request** (đã có script tự lưu JWT token và smoke test RBAC) |
| [`docs/api/hbdt-local.postman_environment.json`](../../docs/api/hbdt-local.postman_environment.json) | Environment chạy **Local** (`http://localhost:8080`, AI `http://localhost:8000`) |
| [`docs/api/hbdt-prod.postman_environment.json`](../../docs/api/hbdt-prod.postman_environment.json) | Environment chạy **Production** (`https://hbdt-backend.onrender.com`, Frontend `https://hbdt-software-testing.vercel.app`) |

> **Quy tắc bảo mật:** Không nhập và commit mật khẩu, JWT token, `sepayApiKey`, hoặc `aiServiceSecret` thật vào các file JSON trong repo. Khi dùng trong Postman, điền giá trị vào cột **Current Value** (chỉ lưu local trên máy).

## 2. Cấu trúc 12 thư mục trong Collection

| Thư mục | Số request | Nội dung chính |
|---|---:|---|
| `00. Observability, Health & OpenAPI` | 7 | `/actuator/health`, `/v3/api-docs`, Swagger UI, `/api/public/*`, `/api/reference/*` |
| `01. Authentication & Onboarding` | 11 | 3 request `[Quick Login]` theo role + toàn bộ `/api/auth/*` và consent |
| `02. RBAC & Security Smoke Tests` | 5 | Test `401` (không token), `403` (Owner/Employee gọi endpoint Admin), SePay webhook thiếu key |
| `03. Products, Categories, Units & Pricing` | 29 | Sản phẩm, danh mục, đơn vị tính, bảng giá, import sản phẩm |
| `04. Inventory, Stock Imports & Low Stock` | 16 | Tồn kho hiện tại, nhập kho, điều chỉnh kho, cảnh báo sắp hết, sổ kho |
| `05. Customers, Debts & Sales Orders (POS)` | 20 | Khách hàng, công nợ, đơn bán hàng POS, sổ bán hàng |
| `06. Accounting (Circular 88) & Revenue Ledger` | 8 | Sổ kế toán TT88 (S1/S2/S4), mẫu biểu, sổ doanh thu & biểu đồ |
| `07. Owner, Employees, Templates & Reports` | 49 | Hồ sơ hộ kinh doanh, nhân viên, coupon owner, mẫu báo cáo, duyệt báo cáo |
| `08. Subscriptions, Coupons, Payments & SePay` | 40 | Gói dịch vụ, vòng đời subscription, coupon nền tảng, hóa đơn, thanh toán, SePay webhook |
| `09. Admin, Manager, Analytics, Feedback & Notifications` | 44 | Quản trị user/feature/plan/announcement, manager, analytics, feedback, thông báo |
| `10. AI Service (Spring Proxy & FastAPI Direct)` | 9 | 5 endpoint qua Spring Boot (`/api/ai/*`) + 4 endpoint gọi thẳng FastAPI (`{{aiBaseUrl}}`) |
| `11. Seed Data (Dev / Test Only)` | 9 | Endpoint seed dữ liệu (chỉ dùng khi test local/dev) |

## 3. Cách import vào Postman (làm 1 lần)

1. Mở ứng dụng **Postman** (Desktop hoặc Web).
2. Bấm **Import** (góc trên bên trái) -> kéo thả cả 3 file JSON ở mục 1 vào.
3. Ở góc trên bên phải (ô chọn Environment), chọn:
   - **HBDT Local Development** khi chạy backend trên máy (`.\run-backend.bat`).
   - **HBDT Production (Render + Vercel)** khi test trực tiếp bản đã deploy.
4. Vào icon con mắt (Environment quick look) -> **Edit** -> điền vào cột **Current Value**:
   - `ownerUsername` / `ownerPassword`
   - `adminUsername` / `adminPassword`
   - `employeeUsername` / `employeePassword`
   - `sepayApiKey` (nếu test webhook SePay)
   - `aiServiceSecret` (nếu gọi trực tiếp AI Service local port `8000`)

## 4. Quy trình test chuẩn theo từng bước

### Bước 1: Kiểm tra server đang sống
- Mở `00. Observability, Health & OpenAPI` -> chạy **`GET Actuator Health`**.
- Kết quả đạt khi trả về `200 OK` và `{"status": "UP"}` *(trên Render Free, lần đầu có thể mất 2 đến 4 phút để thức dậy)*.

### Bước 2: Đăng nhập lấy token tự động
Mở `01. Authentication & Onboarding`, chạy 1 hoặc cả 3 request:
- **`[Quick Login] Owner -> saves ownerToken & accessToken`**
- **`[Quick Login] Admin -> saves adminToken & accessToken`**
- **`[Quick Login] Employee -> saves employeeToken & accessToken`**

Script kiểm thử trong từng request sẽ tự động lưu:
- `accessToken` và `token` (token dùng chung cho toàn bộ các request `Inherit auth from parent`)
- `ownerToken`, `adminToken`, `employeeToken` (token riêng để chạy test phân quyền RBAC)
- `refreshToken`, `userId`, `businessId`

### Bước 3: Chạy kiểm thử phân quyền RBAC (`401`/`403`)
- Sau khi chạy `[Quick Login]` cho Owner và Employee, bấm dấu `...` trên thư mục **`02. RBAC & Security Smoke Tests`** -> **Run folder**.
- Toàn bộ 5/5 assertion phải **PASS** (`401` khi thiếu token/key, `403` khi sai role).

### Bước 4: Test các nhóm nghiệp vụ chính
- Chạy lần lượt các thư mục `03` đến `10`.
- Các request có tham số đường dẫn dạng `{{id}}`, `{{productId}}` hoặc body mẫu `{}`: mở tab **Body** / biến Environment để điền dữ liệu thật trước khi bấm **Send**.
- Muốn xem cấu trúc JSON chuẩn của từng DTO mới nhất: chạy **`GET OpenAPI Docs JSON`** (`/v3/api-docs`).

## 5. Chạy tự động bằng Newman (tùy chọn từ terminal)

Nếu đã cài `newman` (`npm install -g newman`):

```powershell
# Chạy smoke test Health + Auth + RBAC trên Local
newman run docs/api/hbdt-api.postman_collection.json `
  -e docs/api/hbdt-local.postman_environment.json `
  --folder "00. Observability, Health & OpenAPI"

# Chạy trên Production (Render)
newman run docs/api/hbdt-api.postman_collection.json `
  -e docs/api/hbdt-prod.postman_environment.json `
  --folder "00. Observability, Health & OpenAPI"
```

## 6. Checklist chạy thử (`STH-13`)

| Nhóm API | Kịch bản chính | Kết quả | Ghi chú / Bug |
|---|---|---|---|
| `00` Health / OpenAPI | `GET /actuator/health`, `GET /v3/api-docs` | Chưa chạy | |
| `01` Auth | Quick Login Owner/Admin/Employee, refresh token | Chưa chạy | |
| `02` RBAC & Security | 5 smoke test `401`/`403` | Chưa chạy | |
| `03` Products & Pricing | Danh sách, tạo, sửa, tìm kiếm, bảng giá | Chưa chạy | |
| `04` Inventory | Nhập kho, tồn hiện tại, điều chỉnh tồn | Chưa chạy | |
| `05` Customers, Debts & POS | Tạo khách, ghi nợ, thanh toán, tạo đơn POS | Chưa chạy | |
| `06` Accounting TT88 | Xem sổ S1, S2, S4, biểu đồ doanh thu | Chưa chạy | |
| `07` Owner & Employees | Quản lý nhân viên, mẫu biểu, báo cáo | Chưa chạy | |
| `08` Subscriptions & SePay | Gói dịch vụ, webhook health, thanh toán | Chưa chạy | |
| `09` Admin & Manager | Quản lý user, feature flag, analytics, feedback | Chưa chạy | |
| `10` AI Service | `POST /api/ai/parse-order`, FastAPI `/health` | Chưa chạy | |
