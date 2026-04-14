package webthuedocuoi.services;

import java.util.List;
import webthuedocuoi.model.NguoiDung;

public interface NguoiDungService {
    List<NguoiDung> getAll();
    void save(NguoiDung nguoiDung);
    
    // 2 hàm phục vụ cho Đăng Ký và Đăng Nhập
    NguoiDung findByTenDangNhap(String tenDangNhap);
    NguoiDung checkLogin(String tenDangNhap, String matKhau);
    
    // THÊM HÀM NÀY ĐỂ FIX LỖI Ở CONTROLLER NÈ
    void delete(Long id);
}