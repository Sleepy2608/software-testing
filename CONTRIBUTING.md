# 🤝 HƯỚNG DẪN ĐÓNG GÓP MÃ NGUỒN (CONTRIBUTING GUIDELINES)

> **Dự án:** Nền tảng Hỗ trợ Chuyển đổi Số cho Hộ Kinh doanh (Platform to Support Digital Transformation for Household Businesses - HBDT)  
> **Áp dụng cho:** Tất cả các thành viên trong nhóm phát triển và các cộng tác viên đóng góp mã nguồn.  
> **Ngôn ngữ cam kết:** Java 21 (Spring Boot 3.3), TypeScript / React 19 (Next.js 16), Python 3.12 (FastAPI).

Cảm ơn bạn đã tham gia phát triển dự án **HBDT Platform**! Tài liệu này quy định toàn bộ tiêu chuẩn về quy trình làm việc nhóm trên Git, quy ước đặt tên commit, chiến lược phân nhánh và tiêu chí kiểm thử nhằm đảm bảo mã nguồn luôn ổn định, chất lượng và dễ bảo trì.

---

## 1. Chiến Lược Phân Nhánh (Branching Strategy)

Dự án áp dụng mô hình **Git Feature Branch Workflow** xoay quanh nhánh chính `main`:

```
main        ──────●───────────────●──────────────────────●────── (Default / Active)
                  │               ▲                      ▲
                  │ (Checkout)    │ (PR)                 │ (PR)
feature/...       └───────────────┘                      │
fix/...           └──────────────────────────────────────┘
docs/...          └──────────────────────────────────────┘
```

### 1.1. Nhánh chính (Long-lived Branch)
* **`main`**: Nhánh mặc định của dự án, chứa phiên bản ổn định nhất đã qua CI/CD (Backend, Frontend, AI Service, Docker build, Gitleaks, CodeQL). Mọi thay đổi nên đi qua Pull Request từ nhánh công việc.

### 1.2. Quy ước đặt tên nhánh công việc (Feature/Task Branches)
Mỗi khi bắt đầu làm một nhiệm vụ (Task / Issue / Ticket Jira `STH`), hãy tạo một nhánh mới từ `main` theo tiền tố quy định:

| Tiền tố nhánh | Mục đích sử dụng | Ví dụ thực tế trong dự án |
| :--- | :--- | :--- |
| `feature/` hoặc `feat/` | Phát triển tính năng mới | `feat/sepay`, `feature/AI_Service`, `feature/rbac` |
| `fix/` | Sửa lỗi (bug fixes) | `fix/refresh-jwt-token`, `fix/security-alerts` |
| `test/` | Thêm hoặc cập nhật kiểm thử, test plan, test case | `test/pos-order-flow`, `test/api-postman` |
| `ui/` | Tinh chỉnh giao diện người dùng | `ui/payment`, `ui/adjust-manager-ui` |
| `docs/` | Bổ sung, cập nhật tài liệu | `docs/audit-and-update-srs`, `docs/update-community-standards` |
| `ci/` hoặc `chore/` | Cấu hình CI/CD, Jira, bảo mật, seed data | `ci/enhance-coverage-and-security`, `chore/jira-tracking-config` |
| `refactor/` | Tái cấu trúc mã nguồn (không đổi tính năng) | `refactor/seed-service-validation` |

*Lệnh tạo nhánh:*
```bash
git checkout main
git pull origin main
git checkout -b docs/ten-cong-viec
```

---

## 2. Quy Ước Đặt Tên Commit (Commit Message Conventions)

Lịch sử commit của HBDT được chuẩn hóa chặt chẽ để phục vụ tra cứu, sinh Changelog và theo dõi tiến độ. Mỗi commit message cần tuân theo định dạng chuẩn:

```
[TYPE] <mô tả ngắn gọn về thay đổi>
hoặc
type(scope): <mô tả ngắn gọn về thay đổi>
```

### 2.1. Bảng phân loại Commit Type được sử dụng trong dự án

| Commit Type | Ý nghĩa & Khi nào sử dụng | Ví dụ thực tế từ lịch sử Git của dự án |
| :--- | :--- | :--- |
| **`[FEAT]`** hoặc `feat:` | Thêm mới tính năng hoặc mở rộng chức năng nghiệp vụ | `[FEAT] default to official qr-code.jpg and add toggle between official QR and dynamic VietQR`<br>`[FEAT] implement automated bank transfer webhook listener and subscription activation for sepay`<br>`[FEAT] support 20-character alphanumeric bypass key` |
| **`[FIX]`** hoặc `fix:` | Sửa lỗi nghiệp vụ, logic tính toán hoặc lỗi giao diện | `[FIX] full SePay integration fixes for transfer syntax, webhook reliability and polling`<br>`[FIX] correct recipient bank account number to 107882760609 from qr-code.jpg`<br>`[FIX] allow deleting leading zero on maxUses input` |
| **`[UI]`** | Chỉnh sửa kiểu dáng (CSS/Tailwind), bố cục, animation hoặc component giao diện | `[UI] Minor adjustment on qr options`<br>`[UI] Adjust minor issues of UI`<br>`[UI] Seperate UI of changing plan and subcription register plan` |
| **`[DOCS]`** hoặc `docs:` | Cập nhật tài liệu kỹ thuật, hướng dẫn sử dụng, test cases | `docs: synchronize all project documentation, test cases and update revision dates to 04/11/2026 for SePay integration`<br>`[DOCS] Update streamline for team members in docs/final-report/phan-cong-nhiem-vu-nhom.md`<br>`[DOCS] summary docs/* folder` |
| **`[TEST]`** hoặc `test:` | Thêm mới hoặc sửa đổi bộ kiểm thử Unit Test / Integration Test | `[TEST] add unit tests for bypass key services and fix AiServiceTest constructor` |
| **`[CHORE]`** hoặc `chore:` | Cấu hình dự án, seed database, cập nhật `.gitignore`, dependencies | `chore: seed data`<br>`[CHORE] update gitignore`<br>`chore(seed): update database seed data and bypass keys` |
| **`[GRAPHIFY]`** | Cập nhật đồ thị tri thức kiến trúc mã nguồn (GraphRAG) | `[GRAPHIFY] add graphify (code and project architecture in graph)` |
| **`[REFACTOR]`** | Tái cấu trúc mã nguồn, dọn dẹp code thừa mà không thay đổi hành vi | `[REFACTOR] simplify transaction query logic in SepayWebhookService` |

### 2.2. Những điểm cần lưu ý khi viết Commit:
* Dùng thì hiện tại, thể mệnh lệnh (vd: `add bypass key...`, `fix webhook...`, không dùng `added...` hay `fixed...`).
* Viết súc tích nhưng nêu rõ bản chất vấn đề được giải quyết.
* Không commit chung nhiều thay đổi không liên quan vào cùng một commit (hãy tách nhỏ các commit có ý nghĩa độc lập).

---

## 3. Quy Trình Đóng Góp Từng Bước (Contribution Step-by-Step)

```mermaid
flowchart LR
    A["1. Pull main mới nhất"] --> B["2. Tạo nhánh riêng"]
    B --> C["3. Code & Viết Test"]
    C --> D["4. Chạy kiểm tra Pre-flight"]
    D --> E["5. Commit theo chuẩn"]
    E --> F["6. Mở Pull Request (PR)"]
    F --> G["7. Review & Merge vào main"]
```

### Bước 1: Đồng bộ mã nguồn
Luôn đảm bảo nhánh `main` trên máy local trùng khớp với remote trước khi làm việc:
```bash
git checkout main
git pull origin main
```

### Bước 2: Tạo nhánh công việc
```bash
git checkout -b test/ten-nhiem-vu
```

### Bước 3: Phát triển mã nguồn & kiểm thử cục bộ
* **Đường dẫn thư mục dự án:** Tuyệt đối không đặt trong thư mục có dấu tiếng Việt hoặc khoảng trắng (vd: tránh `D:\Đồ Án\...`, dùng `D:\Projects\software-testing`).
* **Biến môi trường:** Không thay đổi các giá trị mặc định của hệ thống trong file `.env.example`. File `.env` và `.env.jira` thật phải nằm trong `.gitignore`.

### Bước 4: Kiểm tra chất lượng trước khi commit (Pre-flight Checklist)
Trước khi tạo commit và đẩy code lên, bạn **bắt buộc** phải kiểm tra thành công các tiêu chí sau:

1. **Backend Java Spring Boot:**
   ```powershell
   cd Code/Server
   # Đảm bảo JAVA_HOME trỏ đến JDK 21
   .\mvnw clean test -B --no-transfer-progress
   ```
   *(Toàn bộ Unit Tests phải pass, không phát sinh lỗi biên dịch).*

2. **Frontend Next.js:**
   ```powershell
   cd Code/Client/src/frontend
   # Kiểm tra lỗi cú pháp TypeScript
   npx tsc --noEmit
   # Chạy toàn bộ unit tests kèm coverage
   npm run test:coverage
   ```
   *(0 lỗi Type check, toàn bộ test cases pass).*

3. **AI Service (Python FastAPI):**
   ```powershell
   cd Code/AI
   python -m compileall .
   python -m unittest discover -s tests -p "test_*.py"
   ```

### Bước 5: Tạo Commit và Push nhánh
```bash
git add <cac-file-thay-doi>
git commit -m "test(scope): mo ta ngan gon"
git push -u origin test/ten-nhiem-vu
```

### Bước 6: Mở Pull Request (PR)
* Truy cập repository trên GitHub: `https://github.com/Sleepy2608/software-testing`
* Chọn **Compare & pull request**.
* **Base branch:** Chọn `main`.
* **Title:** Điền theo đúng định dạng commit (vd: `feat(payment): tích hợp webhook SePay` hoặc `[TEST] bổ sung test case POS`).
* **Nội dung PR:** Mô tả tóm tắt thay đổi, liên kết Issue (`Closes #...`), danh sách test đã chạy, đính kèm ảnh minh họa nếu có.
* **Quy ước Label / Milestone khi đồng bộ từ Jira `STH`:** gắn Milestone (`Sprint 0`..`Sprint 8`), Work Type (`Task`/`Bug`/`Feature`), label phù hợp (`task`, `bug`, `enhancement`, `documentation`), **không** gắn label `sprint-*` hoặc `priority:*`.
* Gán **Reviewer** (Team Leader hoặc thành viên phụ trách mảng liên quan).

### Bước 7: Phê duyệt và Merge
* Ít nhất 1 reviewer xem xét và chấp thuận (Approved), toàn bộ check CI Pipeline và CodeQL trên PR xanh.
* Xử lý hết các xung đột (nếu có) bằng cách merge/rebase `main` vào nhánh cá nhân trước khi merge ngược lại.

---

## 4. Các Quy Tắc An Toàn Git Bắt Buộc (Strict Safety Rules)

> [!CAUTION]
> **NHỮNG HÀNH ĐỘNG TUYỆT ĐỐI BỊ NGHIÊM CẤM:**
> 1. **TUYỆT ĐỐI KHÔNG `git push --force`** lên nhánh dùng chung (`main`).
> 2. **KHÔNG COMMIT TRỰC TIẾP** các thay đổi lớn vào `main` khi chưa thông qua Pull Request.
> 3. **KHÔNG COMMIT CÁC TÀI LIỆU NHẠY CẢM:** Mật khẩu MySQL thật, API Key riêng tư (`BAI_API_KEY`, `SEPAY_SECRET_KEY`), file `.env`, `.env.jira`.
> 4. **KHÔNG COMMIT FILE RÁC & BUILD ARTIFACTS:**
>    - Thư mục build: `target/`, `.next/`, `node_modules/`, `build/`
>    - Thư mục môi trường ảo Python: `.venv/`, `__pycache__/`
>    - File cache tạm của Graphify: `.graphify/cache/`, `.graphify_ast.json`, `.graphify_extract.json` (chỉ dùng `git add -f` cho các file tài liệu tổng hợp của Graphify).

---

## 5. Danh Sách Thành Viên Nhóm (Môn Kiểm Thử Phần Mềm)

Mọi thắc mắc về test plan, kiểm thử API/Postman, SonarQube, CI/CD hoặc review PR, vui lòng liên hệ nhóm thực hiện môn **Software Testing**:

| STT | Họ và tên | MSSV | GitHub |
| :---: | :--- | :---: | :--- |
| 1 | **Nguyễn Lê Huy Tâm** (Leader) | `056206011188` | [@Sleepy2608](https://github.com/Sleepy2608) |
| 2 | **Nguyễn Ngọc Gia Bảo** | `079206008279` | [@Baon5824](https://github.com/Baon5824) |
| 3 | **Võ Duy Hưng** | `075206008335` | [@dhun10](https://github.com/dhun10) |
| 4 | **Phan Viết Vỹ** | `067206006378` | [@VietVyIT](https://github.com/VietVyIT) |
| 5 | **Huỳnh Đình Chấn** | `077206002307` | [@Chan-2006](https://github.com/Chan-2006) |

*Ghi công nhóm phát triển mã nguồn gốc (đồ án Lập trình Java): xem tại [docs/final-report/phan-cong-nhiem-vu-nhom.md](docs/final-report/phan-cong-nhiem-vu-nhom.md).*

---
*Chúc nhóm phát triển làm việc hiệu quả và cùng đưa đồ án HBDT Platform về đích xuất sắc!*

