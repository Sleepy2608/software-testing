# Báo cáo tổng kết tuần 1 (Sprint 0 + Sprint 1)

- **Dự án:** Software Testing HBDT (`STH`)
- **Jira:** https://software-testing-hbdt.atlassian.net/jira/software/projects/STH/summary
- **Repository:** https://github.com/Sleepy2608/software-testing
- **Ngày cập nhật khung báo cáo:** 28/12/2026
- **Task liên quan:** `STH-17`

## 1. Tổng kết Sprint 0 (đã hoàn thành, milestone `Sprint 0` đã đóng)

| Jira | GitHub | Nội dung | Trạng thái |
|---|---|---|---|
| `STH-1` | [#2](https://github.com/Sleepy2608/software-testing/issues/2) | Clone project để làm testing | `Done` / `closed` |
| `STH-2` | [#3](https://github.com/Sleepy2608/software-testing/issues/3) | Xác nhận thành viên nhóm và nộp danh sách (5 thành viên) | `Done` / `closed` |
| `STH-3` | [#4](https://github.com/Sleepy2608/software-testing/issues/4) | Xác nhận và giúp các thành viên đều chạy được dự án | `Done` / `closed` |
| `STH-4` | [#5](https://github.com/Sleepy2608/software-testing/issues/5) | Xác định các file tài liệu SRS và Testing có sẵn | `Done` / `closed` |
| `STH-6` | [#6](https://github.com/Sleepy2608/software-testing/issues/6) | Tạo repo GitHub và thêm các thành viên | `Done` / `closed` |

## 2. Tiến độ Sprint 1 (tính đến 28/12/2026)

### Đã hoàn thành
- **`STH-8` ([#8](https://github.com/Sleepy2608/software-testing/issues/8)):** Chuẩn hóa Issue/PR templates, tạo 9 milestones (`Sprint 0` đến `Sprint 8`), đồng bộ issues Sprint 0, thiết lập rules `.agents/jira-edit/jira_edit_agents.md` (không gắn label sprint hay priority).
- **`STH-9` ([#9](https://github.com/Sleepy2608/software-testing/issues/9)):** Nâng cấp CI/CD (JaCoCo, `npm run test:coverage`, `Code/AI/tests/test_api.py` + `coverage`, `docker compose build`, Gitleaks) và thêm `permissions: contents: read` (PR #7, commit `53fd4ab`).
- **`STH-10` ([#10](https://github.com/Sleepy2608/software-testing/issues/10)):** Đổi `topic-requirements.txt` sang `.md` để sửa lỗi Dependabot `pip` (`b44a8fc`), xóa `.github/dependabot.yml`, xử lý các cảnh báo CodeQL `#5`, `#6`, `#7`, `#8`, `#9`, `#11` về `0` cảnh báo mở (`94a350d`, `224b135`, `3804821`).
- **`STH-11` ([#11](https://github.com/Sleepy2608/software-testing/issues/11)):** Cập nhật SRS lên `v1.5`, đồng bộ `docs/README.md` và các tài liệu bị lệch URL repo cũ (đã merge qua PR #18, commit `8018caf`).
- **Community Standards:** Cập nhật `README.md`, `README.en.md`, `CONTRIBUTING.md`, `SECURITY.md`, `CHANGELOG.md` và tách rõ nhóm Software Testing (5 thành viên) phía trên nhóm đồ án Java gốc (nhánh `docs/update-community-standards`).

### Đang triển khai / Chưa hoàn thành
- `STH-12` (`#12`): Thiết lập cấu hình và biến môi trường trên Postman.
- `STH-13` (`#13`): Kiểm tra và chạy thử API collection trên Postman.
- `STH-14` (`#14`): Cài đặt và tích hợp SonarQube / SonarCloud.
- `STH-15` (`#15`): Deploy dự án lên môi trường kiểm thử/demo chung (đã cấu hình `NEXT_PUBLIC_API_URL`, Spring Security CORS và env admin seed).
- `STH-16` (`#16`): Chốt phân công vai trò trong Test Plan và thiết kế bổ sung Test Case / Unit Test.

## 3. Số liệu kiểm chứng đã ghi nhận

- Frontend unit tests (`npm test`): `100/100 passed`, `npx tsc --noEmit`: exit `0`.
- AI heuristic parser tests (`test_heuristic_parser.py`): `10/10 passed`.
- Backend compile (JDK 21): `BUILD SUCCESS`.
- CodeQL open alerts trên nhánh `main`: `0`.

## 4. Ghi chú họp tuần (Weekly Meeting Summary)

- Thời gian / Thành viên tham dự: *(điền khi họp)*
- Các vấn đề / rủi ro cần chú ý: *(điền khi họp)*
- Mục tiêu tuần tiếp theo: *(điền khi họp, gồm chuẩn bị giới thiệu công nghệ cho tuần 3)*
