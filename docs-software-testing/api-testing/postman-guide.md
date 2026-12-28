# Hướng dẫn kiểm thử API bằng Postman

Tài liệu phục vụ 2 task **`STH-12`** (thiết lập cấu hình) và **`STH-13`** (chạy thử collection).

## 1. File nguồn có sẵn

- Collection v2.1: [`docs/api/hbdt-api.postman_collection.json`](../../docs/api/hbdt-api.postman_collection.json)
- Environment mẫu (local): [`docs/api/hbdt-local.postman_environment.json`](../../docs/api/hbdt-local.postman_environment.json)
- Tài liệu API gốc: [`docs/api/README.md`](../../docs/api/README.md)

## 2. Cách import và cấu hình (`STH-12`)

1. Mở Postman -> **Import** -> chọn 2 file JSON ở mục 1.
2. Chọn environment vừa import ở góc trên bên phải.
3. Kiểm tra các biến chính (tuyệt đối không commit token hoặc mật khẩu thật lên repo):
   - `baseUrl`: `http://localhost:8080` (hoặc URL HTTPS của Backend deploy khi test online).
   - `token` / `accessToken`: tự động cập nhật sau khi gọi request đăng nhập.
4. Gọi `GET {{baseUrl}}/actuator/health` để xác nhận Backend trả về `{"status":"UP"}`.

## 3. Checklist chạy thử (`STH-13`)

| Nhóm API | Kịch bản chính | Kết quả | Ghi chú / Bug |
|---|---|---|---|
| Health / OpenAPI | `GET /actuator/health`, `GET /v3/api-docs` | Chưa chạy | |
| Auth & RBAC | Đăng nhập, refresh token, gọi endpoint sai quyền (`401`/`403`) | Chưa chạy | |
| Products & Categories | Danh sách, tạo, sửa, tìm kiếm | Chưa chạy | |
| Inventory | Nhập kho, tồn hiện tại, điều chỉnh tồn | Chưa chạy | |
| Customers & Debts | Tạo khách, ghi nợ, thanh toán một phần | Chưa chạy | |
| Sales Orders (POS) | Tạo đơn, trừ tồn, hủy đơn hoàn tồn | Chưa chạy | |
| Accounting TT88 | Xem sổ S1, S2, S4 | Chưa chạy | |
| AI Service | `POST /api/ai/parse-order` (fallback heuristic) | Chưa chạy | |
| SePay Webhook | `GET /api/sepay/webhook/health` | Chưa chạy | |
