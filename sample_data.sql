-- Tạo database
CREATE DATABASE IF NOT EXISTS quanlysinhvien;
USE quanlysinhvien;

-- Dữ liệu mẫu cho bảng Lop
INSERT INTO Lop (TenLop) VALUES 
('CNTT01'),
('CNTT02'),
('CNTT03'),
('KTPM01'),
('KTPM02');

-- Dữ liệu mẫu cho bảng MonHoc
INSERT INTO MonHoc (MaMon, TenMonHoc) VALUES 
('IT001', 'Lập trình Java'),
('IT002', 'Cơ sở dữ liệu'),
('IT003', 'Lập trình Web'),
('IT004', 'Cấu trúc dữ liệu và giải thuật'),
('IT005', 'Hệ điều hành'),
('IT006', 'Mạng máy tính'),
('IT007', 'Công nghệ phần mềm'),
('IT008', 'Phân tích thiết kế hệ thống');

-- Dữ liệu mẫu cho bảng SinhVien
INSERT INTO SinhVien (MSSV, HoTen, NgaySinh, Email, MaLop) VALUES 
('2021600001', 'Nguyễn Văn An', '2003-01-15', 'nguyenvanan@email.com', 1),
('2021600002', 'Trần Thị Bình', '2003-02-20', 'tranthbinh@email.com', 1),
('2021600003', 'Lê Văn Cường', '2003-03-10', 'levancuong@email.com', 2),
('2021600004', 'Phạm Thị Dung', '2003-04-05', 'phamthidung@email.com', 2),
('2021600005', 'Hoàng Văn Em', '2003-05-12', 'hoangvanem@email.com', 3),
('2021600006', 'Vũ Thị Phương', '2003-06-18', 'vuthiphuong@email.com', 3),
('2021600007', 'Đỗ Văn Giang', '2003-07-22', 'dovangiang@email.com', 4),
('2021600008', 'Bùi Thị Hương', '2003-08-30', 'buithihuong@email.com', 4),
('2021600009', 'Đinh Văn Inh', '2003-09-14', 'dinhvaninh@email.com', 5),
('2021600010', 'Phan Thị Kim', '2003-10-25', 'phanthikim@email.com', 5);

-- Dữ liệu mẫu cho bảng SinhVien_MonHoc (quan hệ nhiều-nhiều)
INSERT INTO SinhVien_MonHoc (MSSV, MaMon) VALUES 
('2021600001', 'IT001'),
('2021600001', 'IT002'),
('2021600001', 'IT003'),
('2021600002', 'IT001'),
('2021600002', 'IT004'),
('2021600003', 'IT002'),
('2021600003', 'IT003'),
('2021600004', 'IT001'),
('2021600004', 'IT005'),
('2021600005', 'IT003'),
('2021600005', 'IT006'),
('2021600006', 'IT001'),
('2021600006', 'IT002'),
('2021600007', 'IT004'),
('2021600007', 'IT007'),
('2021600008', 'IT001'),
('2021600008', 'IT008'),
('2021600009', 'IT002'),
('2021600009', 'IT003'),
('2021600010', 'IT001'),
('2021600010', 'IT006');

-- Xem dữ liệu
SELECT * FROM Lop;
SELECT * FROM MonHoc;
SELECT * FROM SinhVien;
SELECT * FROM SinhVien_MonHoc;
