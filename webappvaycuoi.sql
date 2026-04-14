-- ==============================================
-- 0. DỌN DẸP DATABASE CŨ (ĐỂ CHẠY LẠI KHÔNG BỊ LỖI)
-- Lưu ý: Phải xóa theo thứ tự từ bảng con đến bảng cha
-- ==============================================
CREATE DATABASE IF NOT EXISTS WEB_THUEDOCUOI CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE WEB_THUEDOCUOI;

SET FOREIGN_KEY_CHECKS = 0;

-- Quét sạch mọi tàn dư có thể có
DROP TABLE IF EXISTS CHITIETDATLICH;
DROP TABLE IF EXISTS CHITIETDONHANG; -- Xóa luôn cái rác cũ này (nếu còn)
DROP TABLE IF EXISTS DONDATLICH;
DROP TABLE IF EXISTS SANPHAM;
DROP TABLE IF EXISTS DANHMUC;
DROP TABLE IF EXISTS NGUOIDUNG;

-- ==============================================
-- 1. BẢNG NGUOIDUNG
-- ==============================================
CREATE TABLE NGUOIDUNG (
    MaND BIGINT AUTO_INCREMENT PRIMARY KEY,
    TenDangNhap VARCHAR(50) UNIQUE NOT NULL,
    MatKhau VARCHAR(255) NOT NULL,
    HoTen VARCHAR(100) NOT NULL,
    Email VARCHAR(100) UNIQUE,
    SoDienThoai VARCHAR(15),
    VaiTro VARCHAR(20) DEFAULT 'CUSTOMER'
);

-- ==============================================
-- 2. BẢNG DANHMUC
-- ==============================================
CREATE TABLE DANHMUC (
    MaDM INT AUTO_INCREMENT PRIMARY KEY,
    TenDM VARCHAR(100) NOT NULL,
    MoTa TEXT
);

-- ==============================================
-- 3. BẢNG SANPHAM
-- ==============================================
CREATE TABLE SANPHAM (
    MaSP BIGINT AUTO_INCREMENT PRIMARY KEY,
    MaDM INT NOT NULL,
    TenSP VARCHAR(200) NOT NULL,
    MoTaChiTiet TEXT,
    KichThuoc VARCHAR(20),
    GiaThue DECIMAL(19,2) NOT NULL,
    TienCoc DECIMAL(19,2) NOT NULL DEFAULT 0.00,
    HinhAnh VARCHAR(500),
    TrangThai VARCHAR(50) DEFAULT 'AVAILABLE',
    
    FOREIGN KEY (MaDM) REFERENCES DANHMUC(MaDM) ON DELETE CASCADE
);

-- ==============================================
-- 4. BẢNG DONDATLICH
-- ==============================================
CREATE TABLE DONDATLICH (
    MaDH BIGINT AUTO_INCREMENT PRIMARY KEY,
    MaND BIGINT NOT NULL,
    NgayTao DATETIME DEFAULT CURRENT_TIMESTAMP,
    NgayBatDauThue DATE NOT NULL,
    NgayKetThucThue DATE NOT NULL,
    TongTien DECIMAL(19,2) NOT NULL DEFAULT 0.00,
    TrangThaiDonHang VARCHAR(50) DEFAULT 'PENDING',
    
    FOREIGN KEY (MaND) REFERENCES NGUOIDUNG(MaND) ON DELETE CASCADE
);

-- ==============================================
-- 5. BẢNG CHITIETDATLICH (Đã đổi tên)
-- ==============================================
CREATE TABLE CHITIETDATLICH (
    MaChiTiet BIGINT AUTO_INCREMENT PRIMARY KEY,
    MaDH BIGINT NOT NULL,
    MaSP BIGINT NOT NULL,
    GiaThueLucDau DECIMAL(19,2) NOT NULL,
    
    FOREIGN KEY (MaDH) REFERENCES DONDATLICH(MaDH) ON DELETE CASCADE,
    FOREIGN KEY (MaSP) REFERENCES SANPHAM(MaSP) ON DELETE CASCADE
);

-- ==============================================
-- ==============================================
-- THÊM DỮ LIỆU MẪU (MOCK DATA)
-- ==============================================
-- ==============================================

-- 1. THÊM NGUOIDUNG
INSERT INTO NGUOIDUNG (TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, VaiTro) VALUES
('admin_wedding', 'hashed_pass_admin', 'Nguyễn Trà My', 'nguyentramy@cuoi.com', '0901234567', 'ADMIN'),
('client_van', 'hashed_pass_001', 'Phạm Lê Vân', 'phamlevan@gmail.com', '0912345678', 'CUSTOMER'),
('client_anh', 'hashed_pass_002', 'Lê Minh Anh', 'leminhanh@outlook.com', '0987654321', 'CUSTOMER'),
('client_hoa', 'hashed_pass_003', 'Trần Thị Thu Hoa', 'tranthuhoa@yahoo.com', '0909111222', 'CUSTOMER'),
('client_duy', 'hashed_pass_004', 'Vũ Thanh Duy', 'vuthanhduy@fpt.vn', '0978333444', 'CUSTOMER');

-- 2. THÊM DANHMUC
INSERT INTO DANHMUC (TenDM, MoTa) VALUES 
('Váy cưới công chúa', 'Thiết kế lộng lẫy, tùng xòe rộng bồng bềnh mang lại vẻ đẹp ngọt ngào, sang trọng như công chúa.'), 
('Váy cưới đuôi cá', 'Thiết kế ôm sát cơ thể, tôn lên những đường cong quyến rũ, phần đuôi xòe nhẹ nhàng đầy tinh tế.'), 
('Váy cưới trễ vai', 'Kiểu dáng khoe khéo bờ vai trần và xương quai xanh gợi cảm, mang nét thanh lịch và nữ tính.'), 
('Váy cưới dáng chữ A', 'Thiết kế cổ điển với phần thân trên ôm và tùng váy xòe nhẹ chữ A, che khuyết điểm tốt và phù hợp với mọi vóc dáng.');

-- 3. THÊM SANPHAM (7 Váy khớp với 4 danh mục trên)
INSERT INTO SANPHAM (MaDM, TenSP, MoTaChiTiet, KichThuoc, GiaThue, TienCoc, HinhAnh, TrangThai) VALUES
(1, 'Váy Cưới Công Chúa Đính Đá Pha Lê', 'Váy cưới thiết kế cao cấp, cúp ngực tim.', 'Freesize', 15000000.00, 5000000.00, '/images/vay_cong_chua_1.jpg', 'AVAILABLE'),
(1, 'Váy Cưới Fairy Tale Xòe Tầng', 'Váy sử dụng vải Tulle rải Sequin tạo hiệu ứng lấp lánh.', 'Size S', 11000000.00, 4000000.00, '/images/vay_cong_chua_2.jpg', 'AVAILABLE'),
(2, 'Váy Cưới Đuôi Cá Ren Pháp Cao Cấp', 'Thiết kế đuôi cá ôm sát body 100% bằng ren Pháp.', 'Size M', 12000000.00, 4000000.00, '/images/vay_duoi_ca_1.jpg', 'AVAILABLE'),
(2, 'Váy Cưới Đuôi Cá Lụa Satin Tối Giản', 'Dáng đuôi cá làm từ lụa satin bóng, sang trọng.', 'Size S', 9500000.00, 3000000.00, '/images/vay_duoi_ca_2.jpg', 'AVAILABLE'),
(3, 'Váy Cưới Trễ Vai Đính Ngọc Trai', 'Dáng trễ vai bồng bềnh che khuyết điểm bắp tay.', 'Size L', 14000000.00, 5000000.00, '/images/vay_tre_vai_1.jpg', 'AVAILABLE'),
(3, 'Váy Cưới Trễ Vai Voan Mỏng', 'Phần tay trễ vai bằng voan mỏng nhẹ nhàng.', 'Size M', 7500000.00, 2000000.00, '/images/vay_tre_vai_2.jpg', 'AVAILABLE'),
(4, 'Váy Cưới Lụa Trắng Dáng A', 'Thiết kế chữ A cổ điển, chiết eo cao.', 'Size M', 8500000.00, 3000000.00, '/images/vay_chu_A_1.jpg', 'AVAILABLE');
-- Cập nhật lại tên file cho đúng với folder images của bạn
UPDATE SANPHAM SET HinhAnh = '/images/vay_cuoi_cong_chua_chinh.jpg' WHERE MaSP = 1;
UPDATE SANPHAM SET HinhAnh = '/images/vay_cuoi_fairy_tale_chinh.jpg' WHERE MaSP = 2;
UPDATE SANPHAM SET HinhAnh = '/images/vay_cuoi_ren_duoi_ca_chinh.jpg' WHERE MaSP = 3;
UPDATE SANPHAM SET HinhAnh = '/images/vay_cuoi_lua_trang_chinh.jpg' WHERE MaSP = 4;
-- Tương tự cho các váy khác...
-- 4. THÊM DONDATLICH
INSERT INTO DONDATLICH (MaND, NgayBatDauThue, NgayKetThucThue, TongTien, TrangThaiDonHang) VALUES
(2, '2026-05-25', '2026-05-27', 29000000.00, 'CONFIRMED'),
(3, '2026-06-10', '2026-06-12', 11000000.00, 'PENDING'),
(4, '2026-04-15', '2026-04-17', 20500000.00, 'COMPLETED');

-- 5. THÊM CHITIETDATLICH
INSERT INTO CHITIETDATLICH (MaDH, MaSP, GiaThueLucDau) VALUES
-- Đơn 1: Khách thuê Váy Công chúa (1) + Trễ vai ngọc trai (5)
(1, 1, 15000000.00),
(1, 5, 14000000.00),
-- Đơn 2: Khách thuê Váy Fairy Tale (2)
(2, 2, 11000000.00),
-- Đơn 3: Khách thuê Đuôi cá ren Pháp (3) + Chữ A (7)
(3, 3, 12000000.00),
(3, 7, 8500000.00);