# Tổng hợp CI/CD, CodeQL và kế hoạch SonarQube

Ghi nhận các thay đổi thuộc **`STH-9`**, **`STH-10`** và phần chờ triển khai cho **`STH-14`**.

## 1. Nâng cấp CI/CD (`.github/workflows/ci.yml`)

- **Backend (Spring Boot 3.3 / Java 21):** build, chạy unit test bằng Maven, xuất artifact `backend-surefire-reports` và `backend-jacoco-coverage` (lưu 7 ngày).
- **Frontend (Next.js 16 / Node 22):** `npm ci`, `npm run test:coverage`, `npm audit --audit-level=high` (advisory), `npm run lint` (advisory), `npx tsc --noEmit`, `npm run build`.
- **AI Service (FastAPI / Python 3.12):** `python -m compileall .`, chạy `unittest` (`test_api.py`, `test_heuristic_parser.py`) kèm `coverage report -m`.
- **Docker Compose:** kiểm tra cú pháp và build image.
- **Secret Scan:** Gitleaks.
- **Quyền tối thiểu:** thêm `permissions: contents: read` ở cấp workflow (commit `53fd4ab`).

## 2. Xử lý Dependabot và CodeQL

- **Dependabot `update-pip-graph`:** đổi `docs/requirements/topic-requirements.txt` sang `topic-requirements.md` (`b44a8fc`) để `pip` không quét nhầm file tài liệu; xóa `.github/dependabot.yml` chưa theo dõi để tránh spam PR nâng dependency.
- **Dependabot alerts (53 cảnh báo cũ):** tắt để giữ nguyên baseline thư viện của môn Software Testing, tránh làm vỡ build/test khi nâng đại trà.
- **CodeQL alerts trên nhánh `main` (đã đưa từ 9 về `0`):**
  - `#1`, `#2`, `#3`, `#10` (`ci.yml` thiếu `permissions:`): tự đóng sau commit `53fd4ab`.
  - `#5`, `#6` (`heuristic_parser.py`): gộp khoảng trắng ngang trước `re.split` để loại bỏ ReDoS bậc hai và bọc `re.escape(name)` (`94a350d`).
  - `#8` (`SecurityConfig.java:63`, CSRF disabled): dismiss vì API dùng `SessionCreationPolicy.STATELESS` với JWT.
  - `#9` (`SeedService.java:83`): `validateTable` trả về tên bảng chuẩn từ allow-list `DatabaseMetaData` (`224b135`), tự đóng trên CodeQL.
  - `#7`, `#11` (`owner/products/page.tsx`): thêm `safeImagePreview` lọc scheme (`/` không `//`, `blob:`, `http:`, `https:`, `data:image/` base64 chặt) và chuẩn hóa URL (`94a350d`, `3804821`); dismiss `#11` (`false positive` do đặc thù rule `js/xss-through-dom` với React `img[src]`).

## 3. Kế hoạch SonarQube / SonarCloud (`STH-14`)

- Chọn nền tảng: *(SonarCloud miễn phí cho repo public hoặc SonarQube Docker local)*.
- Token: lưu trong GitHub Actions Secrets (`SONAR_TOKEN`), không commit vào repository.
- Baseline metrics: *(cập nhật sau lần quét đầu tiên)*.
