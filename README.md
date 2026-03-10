# Hệ thống Quản lý Sinh viên

## Mô tả dự án
Hệ thống quản lý thông tin sinh viên, môn học và lớp học được xây dựng bằng Spring Boot, Spring Data JPA, Thymeleaf và Bootstrap.

## Công nghệ sử dụng
- **Backend**: Spring Boot 4.0.3
- **Database**: MySQL (hoặc SQL Server)
- **ORM**: Spring Data JPA / Hibernate
- **Template Engine**: Thymeleaf
- **Frontend**: Bootstrap 5.3.3
- **Validation**: Jakarta Bean Validation
- **Build Tool**: Maven

## Tính năng chính

### 1. Quản lý Sinh viên
- ✅ Thêm sinh viên mới
- ✅ Cập nhật thông tin sinh viên
- ✅ Xóa sinh viên
- ✅ Tìm kiếm theo MSSV, họ tên, email
- ✅ Phân trang danh sách sinh viên
- ✅ Xác thực dữ liệu đầu vào (MSSV 10 ký tự, email hợp lệ, ngày sinh trong quá khứ)

### 2. Quản lý Môn học
- ✅ Thêm môn học mới
- ✅ Cập nhật thông tin môn học
- ✅ Xóa môn học
- ✅ Tìm kiếm theo mã môn, tên môn học
- ✅ Phân trang danh sách môn học
- ✅ Xác thực dữ liệu (mã môn 1-10 ký tự, tên môn 5-50 ký tự)

### 3. Quản lý Lớp
- ✅ Thêm lớp mới
- ✅ Cập nhật thông tin lớp
- ✅ Xóa lớp
- ✅ Tìm kiếm theo tên lớp
- ✅ Phân trang danh sách lớp
- ✅ Xác thực dữ liệu (tên lớp 1-7 ký tự)

## Cấu trúc dự án

```
src/
├── main/
│   ├── java/com/example/lehoaihuan/
│   │   ├── Controller/
│   │   │   ├── HomeController.java
│   │   │   ├── SinhVienController.java
│   │   │   ├── MonHocController.java
│   │   │   └── LopController.java
│   │   ├── Service/
│   │   │   ├── SinhVienService.java
│   │   │   ├── MonHocService.java
│   │   │   └── LopService.java
│   │   ├── repository/
│   │   │   ├── ISinhVienRepository.java
│   │   │   ├── IMonHocRepository.java
│   │   │   └── ILopRepository.java
│   │   ├── entity/
│   │   │   ├── SinhVien.java
│   │   │   ├── MonHoc.java
│   │   │   └── Lop.java
│   │   └── LehoaihuanApplication.java
│   └── resources/
│       ├── templates/
│       │   ├── index.html
│       │   ├── sinhVien/
│       │   │   ├── list.html
│       │   │   ├── add.html
│       │   │   └── update.html
│       │   ├── monHoc/
│       │   │   ├── list.html
│       │   │   ├── add.html
│       │   │   └── update.html
│       │   └── lop/
│       │       ├── list.html
│       │       ├── add.html
│       │       └── update.html
│       ├── static/
│       │   ├── css/
│       │   └── js/
│       └── application.properties
```

## Cấu hình Database

### MySQL (mặc định)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/quanlysinhvien
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

### SQL Server (tùy chọn)
```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=quanlysinhvien
spring.datasource.username=sa
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## Hướng dẫn cài đặt

### Yêu cầu
- Java 17 hoặc cao hơn
- Maven 3.6+
- MySQL 8.0+ hoặc SQL Server

### Các bước cài đặt

1. **Clone hoặc tải dự án về máy**

2. **Tạo database**
```sql
CREATE DATABASE quanlysinhvien;
```

3. **Cấu hình kết nối database**
   - Mở file `src/main/resources/application.properties`
   - Cập nhật thông tin kết nối database

4. **Build dự án**
```bash
mvn clean install
```

5. **Chạy ứng dụng**
```bash
mvn spring-boot:run
```

Hoặc sử dụng file .jar:
```bash
java -jar target/lehoaihuan-0.0.1-SNAPSHOT.jar
```

6. **Truy cập ứng dụng**
   - Mở trình duyệt và truy cập: `http://localhost:8085`

## Các URL chính

- **Trang chủ**: `http://localhost:8085/`
- **Quản lý Sinh viên**: `http://localhost:8085/sinhVien`
- **Quản lý Môn học**: `http://localhost:8085/monHoc`
- **Quản lý Lớp**: `http://localhost:8085/lop`

## Xác thực dữ liệu

### Sinh viên
- **MSSV**: Bắt buộc, đúng 10 ký tự
- **Họ tên**: Bắt buộc, tối đa 50 ký tự
- **Ngày sinh**: Phải là ngày trong quá khứ
- **Email**: Bắt buộc, phải đúng định dạng email
- **Lớp**: Tùy chọn

### Môn học
- **Mã môn**: Bắt buộc, từ 1-10 ký tự
- **Tên môn học**: Bắt buộc, từ 5-50 ký tự

### Lớp
- **Tên lớp**: Bắt buộc, từ 1-7 ký tự

## Tính năng nâng cao

### Phân trang
- Mặc định: 10 bản ghi/trang
- Có thể thay đổi bằng tham số `size` trong URL
- Ví dụ: `http://localhost:8085/sinhVien?page=0&size=20`

### Tìm kiếm
- Tìm kiếm thời gian thực
- Hỗ trợ tìm kiếm theo nhiều trường
- Kết hợp với phân trang

## Mô hình dữ liệu

### Quan hệ giữa các bảng
- **SinhVien - Lop**: Many-to-One (Nhiều sinh viên thuộc một lớp)
- **SinhVien - MonHoc**: Many-to-Many (Sinh viên có thể học nhiều môn, môn học có nhiều sinh viên)

## Port mặc định
- Server port: `8085` (có thể thay đổi trong `application.properties`)

## Troubleshooting

### Lỗi kết nối database
- Kiểm tra MySQL/SQL Server đang chạy
- Kiểm tra username/password trong `application.properties`
- Kiểm tra database đã được tạo chưa

### Port 8085 đã được sử dụng
- Thay đổi port trong `application.properties`:
```properties
server.port=8086
```

## Tác giả
- Lê Hoài Huân

## Giấy phép
Dự án này được tạo ra cho mục đích học tập.
