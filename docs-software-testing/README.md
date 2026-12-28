# Tài liệu môn Kiểm thử phần mềm (Software Testing)

Thư mục này lưu riêng các tài liệu của môn **Software Testing** cho dự án **HBDT Platform** (kế thừa mã nguồn từ đồ án gốc [Platform-to-support-digital-transformation-for-household-businesses](https://github.com/Sleepy2608/Platform-to-support-digital-transformation-for-household-businesses)). Toàn bộ tài liệu phát triển gốc vẫn được giữ nguyên trong [`docs/`](../docs/README.md).

## Liên kết nhanh

- Jira dự án (`STH`): https://software-testing-hbdt.atlassian.net/jira/software/projects/STH/summary
- GitHub Repository: https://github.com/Sleepy2608/software-testing
- Milestones: `Sprint 0` (đã đóng) đến `Sprint 8`
- SRS v1.5 (kế thừa và cập nhật): [`docs/software-requirement-specification/software-requirement-specification.md`](../docs/software-requirement-specification/software-requirement-specification.md)
- Bộ Test Cases gốc (45 cases): [`docs/testing-documents/test-cases.md`](../docs/testing-documents/test-cases.md)
- OpenAPI & Postman Collection gốc: [`docs/api/README.md`](../docs/api/README.md)

## Thành viên nhóm môn Software Testing

| STT | Họ và tên | MSSV | GitHub | Email | Vai trò kiểm thử |
|---:|---|---|---|---|---|
| 1 | Nguyễn Lê Huy Tâm (Leader) | `056206011188` | [@Sleepy2608](https://github.com/Sleepy2608) | huytamnguyenle2608@gmail.com | Quản lý kế hoạch, CI/CD, bảo mật & review PR |
| 2 | Nguyễn Ngọc Gia Bảo | `079206008279` | [@Baon5824](https://github.com/Baon5824) | baon5824@gmail.com | Phân công chi tiết ở Test Plan |
| 3 | Võ Duy Hưng | `075206008335` | [@dhun10](https://github.com/dhun10) | voduyhung090906.ptr@gmail.com | Phân công chi tiết ở Test Plan |
| 4 | Phan Viết Vỹ | `067206006378` | [@VietVyIT](https://github.com/VietVyIT) | vietvyphan1072006@gmail.com | Phân công chi tiết ở Test Plan |
| 5 | Huỳnh Đình Chấn | `077206002307` | [@Chan-2006](https://github.com/Chan-2006) | dinhchan2006@gmail.com | Phân công chi tiết ở Test Plan |

## Cấu trúc thư mục

| Đường dẫn | Mục đích | Task liên quan |
|---|---|---|
| [`test-plan/test-plan.md`](test-plan/test-plan.md) | Kế hoạch kiểm thử, chiến lược, môi trường và phân công nhóm | `STH-16` |
| [`weekly-reports/week-01-report.md`](weekly-reports/week-01-report.md) | Báo cáo tổng kết tuần 1 (Sprint 0 + Sprint 1) | `STH-17` |
| [`api-testing/postman-guide.md`](api-testing/postman-guide.md) | Hướng dẫn cấu hình, chạy thử Postman và ghi nhận kết quả | `STH-12`, `STH-13` |
| [`quality-and-security/codeql-and-ci-summary.md`](quality-and-security/codeql-and-ci-summary.md) | Tóm tắt nâng cấp CI/CD, xử lý CodeQL và kế hoạch SonarQube | `STH-9`, `STH-10`, `STH-14` |
