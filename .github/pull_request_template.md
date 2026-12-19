<!--
  Tiêu đề PR dùng 1 trong 2 kiểu:
  - [TYPE] <mô tả ngắn>        Ví dụ: [FEAT] Tích hợp cổng thanh toán SePay
  - type(scope): <mô tả ngắn>  Ví dụ: feat(payment): tích hợp webhook SePay và VietQR

  Scope thường dùng: auth, payment, sepay, inventory, order, accounting, tax, customer, admin, ai, ui, seed
-->

## Tóm tắt thay đổi
<!-- Ghi ngắn gọn PR này sửa hoặc thêm gì -->


## Loại thay đổi
- [ ] `[FEAT]` / `feat(scope)`: Tính năng mới
- [ ] `[FIX]` / `fix(scope)`: Sửa lỗi
- [ ] `[UI]` / `ui(scope)`: Chỉnh giao diện (CSS/Tailwind/component)
- [ ] `[DOCS]` / `docs(scope)`: Cập nhật tài liệu
- [ ] `[TEST]` / `test(scope)`: Thêm hoặc sửa test (Unit / Integration)
- [ ] `[REFACTOR]` / `refactor(scope)`: Tái cấu trúc code, không đổi nghiệp vụ
- [ ] `[CHORE]` / `chore(scope)`: Cấu hình, dependencies hoặc seed data
- [ ] `[GRAPH]` / `[DIAGRAM]` / `graph(scope)` / `diagram(scope)`: Cập nhật đồ thị hoặc sơ đồ kiến trúc (Graphify / Archify / Mermaid)

## Phân hệ bị ảnh hưởng
- [ ] Backend: Spring Boot 3.3 / Java 21 (`Code/Server`)
- [ ] Frontend: Next.js 16 / TypeScript / Tailwind CSS (`Code/Client/src/frontend`)
- [ ] AI Microservice: Python FastAPI (`Code/AI`)
- [ ] Database: MySQL schema, migration hoặc seed data
- [ ] Thanh toán: SePay webhook, VietQR hoặc bypass key
- [ ] Kế toán: Sổ sách Thông tư 88/2021/TT-BTC (S1, S2, S4)

## Issue / ticket liên quan
<!-- Ví dụ: Closes #123, Fixes #45, Ref: HBDT-95 -->
- 

## Kiểm thử và ảnh chụp màn hình
- Kịch bản đã test:
- Ảnh minh họa (nếu có):

## Checklist trước khi merge
- [ ] Đúng quy ước trong [CONTRIBUTING.md](CONTRIBUTING.md).
- [ ] Đã kéo bản mới nhất từ `main` (`git pull origin main`).
- [ ] Tiêu đề PR theo kiểu `[TYPE] <mô tả>` hoặc `type(scope): <mô tả>`.
- [ ] Backend build ổn và unit test pass (`.\mvnw test -Dtest="!AiServiceTest"`).
- [ ] Frontend không lỗi type (`npx tsc --noEmit`) và pass test kho (`npm run test:inventory`).
- [ ] Không commit file nhạy cảm (`.env`, mật khẩu DB, API secret key).
- [ ] Không commit file build/cache (`target/`, `.next/`, `node_modules/`, cache tạm).
- [ ] Đã gán ít nhất 1 reviewer.
