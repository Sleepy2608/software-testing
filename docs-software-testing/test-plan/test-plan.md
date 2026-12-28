# Kế hoạch kiểm thử (Test Plan) - HBDT Platform

- **Dự án:** Software Testing HBDT (`STH`)
- **Tài liệu tham chiếu:** [SRS v1.5](../../docs/software-requirement-specification/software-requirement-specification.md), [Bộ 45 Test Cases gốc](../../docs/testing-documents/test-cases.md)
- **Phạm vi tuần 1:** `STH-16` (lên kế hoạch, phân vai trò và chuẩn bị môi trường kiểm thử)

## 1. Mục tiêu kiểm thử

Xác minh các luồng nghiệp vụ chính, API, phân quyền RBAC và bảo mật tĩnh của hệ thống HBDT Platform (Spring Boot `3.3.0`, Next.js `16.2.11`, FastAPI Python `3.12`, MySQL `8.0`) trên cả môi trường local và môi trường deploy dùng chung.

## 2. Phạm vi theo module (SRS v1.5)

| Nhóm | Module | Ưu tiên |
|---|---|---|
| Xác thực & phân quyền | `HBDT-01` đến `HBDT-03` (đăng nhập, refresh token, RBAC 4 vai trò) | Cao |
| Gói thuê bao & thanh toán | `HBDT-04` (SePay webhook, VietQR, bypass key) | Cao |
| Sản phẩm & tồn kho | `HBDT-05`, `HBDT-06` (CRUD, đa đơn vị, nhập kho, cảnh báo tồn thấp) | Cao |
| Khách hàng, công nợ & bán hàng | `HBDT-07`, `HBDT-08` (POS, trả nợ từng phần, hóa đơn) | Cao |
| Trợ lý AI & kế toán TT88 | `HBDT-09`, `HBDT-10` (heuristic fallback, sổ S1/S2/S4) | Trung bình - Cao |
| Báo cáo & quản trị | `HBDT-11`, `HBDT-12` (dashboard, seed data, quản lý mẫu) | Trung bình |

## 3. Chiến lược kiểm thử

1. **Unit & Integration Test tự động (CI/CD):**
   - Backend (`Code/Server`): `.\mvnw clean test -B --no-transfer-progress` kèm báo cáo JaCoCo.
   - Frontend (`Code/Client/src/frontend`): `npx tsc --noEmit` và `npm run test:coverage` (đã pass 100/100 unit test khi rà soát bảo mật).
   - AI Service (`Code/AI`): `python -m compileall .`, `unittest` (`test_api.py`, `test_heuristic_parser.py`) và `coverage`.
2. **API Testing (Postman):**
   - Dùng bộ collection tại [`docs/api/`](../../docs/api/README.md) để kiểm tra positive case (`200`/`201`) và negative case (`400`/`401`/`403` RBAC).
3. **Manual / Functional / UI Testing:**
   - Thực thi dựa trên danh mục 45 test case gốc và bổ sung test case mới cho các lỗi hoặc thay đổi phát sinh trong môn học.
4. **Static Analysis & Security Testing:**
   - GitHub CodeQL (Java/Kotlin, JS/TS, Python, GitHub Actions).
   - Gitleaks secret scan trên CI.
   - SonarQube / SonarCloud (kế hoạch `STH-14`).

## 4. Môi trường kiểm thử

- **Local:** JDK 21, Node.js 22, Python 3.12, MySQL 8.0 hoặc `docker compose up -d --build`.
- **CI:** GitHub Actions (`.github/workflows/ci.yml`, quyền tối thiểu `permissions: contents: read`).
- **Deploy dùng chung (`STH-15`):** Vercel (Frontend), Aiven MySQL / Render (Backend & AI Service).

## 5. Phân công vai trò nhóm (cập nhật sau weekly meeting)

| Thành viên | GitHub | Module / Vai trò phụ trách |
|---|---|---|
| Nguyễn Lê Huy Tâm | `@Sleepy2608` | Leader, CI/CD, bảo mật tĩnh, review PR |
| Nguyễn Ngọc Gia Bảo | `@Baon5824` | *(chốt tại weekly meeting)* |
| Võ Duy Hưng | `@dhun10` | *(chốt tại weekly meeting)* |
| Phan Viết Vỹ | `@VietVyIT` | *(chốt tại weekly meeting)* |
| Huỳnh Đình Chấn | `@Chan-2006` | *(chốt tại weekly meeting)* |

## 6. Tiêu chí hoàn thành (Exit Criteria)

- Toàn bộ workflow CI Pipeline và CodeQL trên `main` xanh (`success`).
- Các test case thuộc phạm vi sprint được thực thi, ghi nhận trạng thái `Pass`/`Fail` và có bằng chứng.
- Mọi lỗi nghiêm trọng phát hiện được ghi thành GitHub Issue nhãn `bug` (kèm các bước tái hiện) và đồng bộ Jira `STH`.
