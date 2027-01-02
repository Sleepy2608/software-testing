# Báo cáo tổng kết tuần 1 (Sprint 0 + Sprint 1)

- Dự án: Software Testing HBDT (`STH`)
- Jira: https://software-testing-hbdt.atlassian.net/jira/software/projects/STH/summary
- Repository: https://github.com/Sleepy2608/software-testing
- Ngày cập nhật: 02/01/2027
- Task liên quan: `STH-17`

## 1. Sprint 0 (đã hoàn thành, milestone `Sprint 0` đã đóng)

| Jira | GitHub | Nội dung | Trạng thái |
|---|---|---|---|
| `STH-1` | [#2](https://github.com/Sleepy2608/software-testing/issues/2) | Clone project để làm testing | `Done` / `closed` |
| `STH-2` | [#3](https://github.com/Sleepy2608/software-testing/issues/3) | Xác nhận thành viên nhóm và nộp danh sách (5 thành viên) | `Done` / `closed` |
| `STH-3` | [#4](https://github.com/Sleepy2608/software-testing/issues/4) | Xác nhận và giúp các thành viên chạy được dự án | `Done` / `closed` |
| `STH-4` | [#5](https://github.com/Sleepy2608/software-testing/issues/5) | Xác định các file tài liệu SRS và Testing có sẵn | `Done` / `closed` |
| `STH-6` | [#6](https://github.com/Sleepy2608/software-testing/issues/6) | Tạo repo GitHub và thêm các thành viên | `Done` / `closed` |

## 2. Sprint 1 (cập nhật đến 02/01/2027)

### Đã hoàn thành trong Sprint 1

- `STH-8` ([#8](https://github.com/Sleepy2608/software-testing/issues/8)): Chuẩn hóa Issue/PR templates, tạo 9 milestones (`Sprint 0` đến `Sprint 8`), đồng bộ issues Sprint 0 và thêm quy chuẩn `.agents/jira-edit/jira_edit_agents.md`.
- `STH-9` ([#9](https://github.com/Sleepy2608/software-testing/issues/9)): Nâng cấp CI/CD (JaCoCo, `npm run test:coverage`, `Code/AI/tests/test_api.py` kèm `coverage`, `docker compose build`, Gitleaks) và giới hạn quyền `permissions: contents: read` (`53fd4ab`).
- `STH-10` ([#10](https://github.com/Sleepy2608/software-testing/issues/10)): Đổi `topic-requirements.txt` sang `.md` để xử lý lỗi Dependabot `pip` (`b44a8fc`), gỡ `.github/dependabot.yml` và xử lý 6 cảnh báo CodeQL (`#5`, `#6`, `#7`, `#8`, `#9`, `#11`) về `0` cảnh báo mở (`94a350d`, `224b135`, `3804821`).
- `STH-11` ([#11](https://github.com/Sleepy2608/software-testing/issues/11)): Cập nhật SRS lên `v1.5` (PR `#18`, `8018caf`), sau đó đồng bộ tiếp lên `v1.6`, lưu lại SRS/test case cũ của đồ án Java trong `docs-software-testing/.srs-and-test-cases/` và thay sơ đồ Jira dạng ASCII bằng file SVG (PR `#30`, `8dc7b6a`).
- `STH-12` ([#12](https://github.com/Sleepy2608/software-testing/issues/12)): Đã hoàn tất cấu hình Postman hợp nhất (PR `#33` `e969fa6` và PR `#34` `5a09765`) tại `docs/api/hbdt-api.postman_collection.json` gồm 39 thư mục và 246 request (231 API theo 33 màn hình giao diện, thêm `00. Health & OpenAPI`, `01. Quick Login & RBAC Smoke Tests` và `AI Service (FastAPI Direct)`), kèm 2 environment sạch secret (`hbdt-local.postman_environment.json`, `hbdt-prod.postman_environment.json`, 83 biến) và hướng dẫn tại `docs-software-testing/api-testing/postman-guide.md`.
- `STH-13` ([#13](https://github.com/Sleepy2608/software-testing/issues/13)) và [#19](https://github.com/Sleepy2608/software-testing/issues/19): Đã hoàn tất chạy kiểm tra API collection trên Postman theo xác nhận của nhóm.
- `STH-14` ([#14](https://github.com/Sleepy2608/software-testing/issues/14)): Tích hợp SonarQube Community Build local (`docker-compose.sonarqube.yml`, `sonar-project.properties`, `run-sonarqube.bat`), thêm workflow `.github/workflows/sonarqube.yml` dùng lockfile `Code/AI/requirements-sonar.lock` (`--require-hashes`), cấu hình LCOV cho Frontend và đã pass SonarCloud trên PR `#32` (`4a7846f`).
- `STH-15` ([#15](https://github.com/Sleepy2608/software-testing/issues/15)), [#21](https://github.com/Sleepy2608/software-testing/issues/21) và `#22`: Deploy Frontend lên Vercel (`https://hbdt-software-testing.vercel.app`) và Backend lên Render (`https://hbdt-backend.onrender.com`), cấu hình MySQL managed (`7df1a42`), SePay webhook chế độ API Key, tắt seed tài khoản `admin`/`admin` mặc định trên `prod` để chuyển sang biến môi trường (PR `#31`, `e123f90`), và nhóm đã xác nhận chạy được hệ thống sau deploy.
- `STH-16` ([#16](https://github.com/Sleepy2608/software-testing/issues/16)): Đã hoàn tất Test Plan tuần 1, phân vai trò kiểm thử và thiết kế bộ Test Case / Unit Test.
- `STH-17` ([#17](https://github.com/Sleepy2608/software-testing/issues/17)): Hoàn thiện báo cáo tổng kết tuần 1 (Sprint 0 + Sprint 1) và nội dung họp tổng kết.
- Các bug đã sửa và đóng issue:
  - `STH-21` ([#24](https://github.com/Sleepy2608/software-testing/issues/24), PR `#23`, `aef7fa9`): Không cho chọn gói Free mặc định (Phan Viết Vỹ).
  - `STH-22` ([#25](https://github.com/Sleepy2608/software-testing/issues/25)), `STH-23` ([#26](https://github.com/Sleepy2608/software-testing/issues/26)), `STH-24` ([#27](https://github.com/Sleepy2608/software-testing/issues/27)), `STH-25` ([#28](https://github.com/Sleepy2608/software-testing/issues/28)) trong PR `#29` (`48f3ce9`): Bắt buộc xác thực SePay webhook, tách `token_type` cho JWT access/refresh, siết CORS/Actuator/Swagger trên `prod`, chuẩn hóa `NEXT_PUBLIC_API_URL` và sửa treo hàng đợi refresh token ở Frontend.
- Tài liệu repo: Cập nhật `README.md`, `README.en.md`, `CONTRIBUTING.md`, `SECURITY.md`, `CHANGELOG.md`, `docs/user-guides/README.md` và tách danh sách nhóm Software Testing (5 thành viên) phía trên nhóm đồ án Java gốc.

### Nhánh kỹ thuật chờ merge vào `main`

- Nhánh `fix/qa-api-bugs` (`d536839`): Sửa 3 lỗi QA ghi nhận từ tài liệu đối chiếu 231 API:
  1. `PricingPlans.tsx` lọc cứng `BASIC` trong khi dữ liệu mẫu Backend dùng `STANDARD`. Đã tách `app/lib/pricingPlans.ts` ưu tiên `STANDARD` và vẫn giữ tương thích với `BASIC` cũ.
  2. `GET /api/accounting/books` ghi DB vào `tax_types`/`tax_obligations`, dễ xung đột khóa duy nhất khi tải song song cùng `/api/accounting/template-reports`. Đã chuyển `getBooks()` sang `@Transactional(readOnly = true)` và chỉ ghi khi gọi `recordTaxPayment()`.
  3. Hai lớp `VerifyOtpRequest` ở `auth.dto` và `owner.dto` trùng tên schema OpenAPI khiến `/v3/api-docs` mất trường `username`. Đã gắn `@Schema(name = "AuthVerifyOtpRequest")` và `@Schema(name = "OwnerVerifyOtpRequest")`.

## 3. Số liệu kiểm chứng

- Frontend (`fix/qa-api-bugs`, `npm run test:coverage`): `106/106` test pass (`95.08%` line coverage trên các file có test), `npx tsc --noEmit` exit `0`.
- Backend (`fix/qa-api-bugs`, `StatutoryAccountingServiceTest` và `VerifyOtpRequestSchemaTest`): `4/4` test pass (`BUILD SUCCESS`).
- AI Service (`Code/AI`): `28/28` test pass, `64%` statement coverage (`499` statements, `178` missed).
- Postman (`docs/api/hbdt-api.postman_collection.json`): `39` thư mục, `246` request, `83` biến môi trường, không chứa secret hardcode.
- CodeQL trên nhánh `main`: `0` cảnh báo mở.
- SonarQube local baseline (`hbdt-software-testing`, Overall Code): Quality Gate `Passed`, `6` Security (`C`), `229` Reliability (`C`), `37` Maintainability (`A`), `5.9%` Coverage trên `19k` lines (lúc quét `jacoco.xml` chỉ có kết quả của một class test nên chưa phản ánh toàn bộ Backend), `2.9%` Duplications, `0` Security Hotspots (`A`).

## 4. Ghi chú họp tuần (Weekly Meeting Summary)

- Thành viên tham dự: Đủ 5/5 thành viên nhóm tham gia họp.
- Kết quả chung: Cả nhóm đã hoàn thành các nhiệm vụ được giao trong tuần 1 (Sprint 0 và Sprint 1).
- Nội dung đã trao đổi trong buổi họp:
  - Đã đối chiếu `#19` (chạy thử Postman) và `#21` (chạy thử bản deploy) với cả 5 thành viên.
  - Đã thống nhất chia 33 thư mục `SCREEN` để chạy checklist `STH-13`, phân vai trò và assignee cho `STH-16`.
  - Theo dõi review và merge PR cho `fix/qa-api-bugs` (`d536839`).
  - Nhắc sửa câu ghi chú chưa phù hợp ở trang 22 file PDF `HBDT - Danh mục 231 API` trước khi nộp.
- Mục tiêu tuần tiếp theo: Mở rộng Unit Test và Test Case theo từng module, chuẩn bị nội dung giới thiệu công nghệ cho tuần 3.
