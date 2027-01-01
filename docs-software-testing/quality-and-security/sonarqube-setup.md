# Hướng dẫn cài đặt và chạy SonarQube

Dự án đã được cấu hình sẵn **SonarQube Community Build** (`sonarqube:community`) tách riêng khỏi `docker-compose.yml` chính để không ảnh hưởng CI build và môi trường deploy.

## Các file cấu hình
- `docker-compose.sonarqube.yml`: chạy SonarQube + PostgreSQL 16 tại `http://localhost:9000`.
- `sonar-project.properties`: cấu hình quét cả 3 phần của monorepo (Backend Java 21 + JaCoCo, Frontend Next.js/TypeScript, AI FastAPI/Python).
- `run-sonarqube.bat`: script khởi động, dừng và quét mã nguồn trên Windows.
- `.github/workflows/sonarqube.yml`: workflow GitHub Actions dùng `SonarSource/sonarqube-scan-action@v9` (tự động bỏ qua nếu chưa cấu hình secrets để không làm đỏ CI).

## 1. Khởi động SonarQube local
Đảm bảo Docker Desktop đang chạy, sau đó mở terminal tại thư mục gốc dự án:

```powershell
.\run-sonarqube.bat start
```

Hoặc dùng trực tiếp Docker Compose:

```powershell
docker compose -f docker-compose.sonarqube.yml up -d
```

Chờ khoảng 30 đến 60 giây rồi mở `http://localhost:9000`:
- Đăng nhập lần đầu: `admin` / `admin` (SonarQube sẽ yêu cầu đổi mật khẩu mới).
- Tạo project thủ công:
  - Project key: `hbdt-software-testing`
  - Display name: `HBDT Software Testing`
- Tạo token (My Account -> Security -> Generate Tokens).

## 2. Chạy quét mã nguồn (Java + TypeScript + Python)
Trước khi quét, chạy test để sinh bytecode Java và báo cáo coverage:

```powershell
cd Code\Server
.\mvnw.cmd test -B --no-transfer-progress
cd ..\..

cd Code\AI
.\venv\Scripts\python.exe -m coverage run --source=src,main -m unittest discover -s tests -p "test_*.py"
.\venv\Scripts\python.exe -m coverage xml -o coverage.xml
cd ..\..

cd Code\Client\src\frontend
npm run test:coverage:lcov
cd ..\..\..
```

Sau đó quét toàn bộ dự án bằng Docker (không cần cài `sonar-scanner` thủ công):

```powershell
$env:SONAR_TOKEN = "squ_thay_bang_token_cua_ban"
.\run-sonarqube.bat scan
```

## 3. Tích hợp vào GitHub Actions (khi có server public hoặc SonarQube Cloud)
Vào GitHub repo -> **Settings** -> **Secrets and variables** -> **Actions**, thêm 2 Repository secrets:
- `SONAR_TOKEN`: token từ SonarQube.
- `SONAR_HOST_URL`: URL server SonarQube (ví dụ `https://sonarcloud.io` nếu dùng SonarQube Cloud, hoặc URL server self-hosted của nhóm).

Khi 2 secret này đã tồn tại, workflow `.github/workflows/sonarqube.yml` sẽ tự động chạy khi push/PR vào `main` hoặc `develop`.

## 4. Dừng SonarQube local

```powershell
.\run-sonarqube.bat stop
```
