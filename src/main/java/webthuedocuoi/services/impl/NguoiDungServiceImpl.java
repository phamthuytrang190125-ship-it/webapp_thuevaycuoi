package webthuedocuoi.services.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import webthuedocuoi.model.NguoiDung;
import webthuedocuoi.repository.NguoiDungRepository;
import webthuedocuoi.services.NguoiDungService;

@Service
public class NguoiDungServiceImpl implements NguoiDungService {

    @Autowired
    private NguoiDungRepository repo;

    @Override
    public List<NguoiDung> getAll() {
        return repo.findAll();
    }

    @Override
    public void save(NguoiDung nguoiDung) {
        repo.save(nguoiDung);
    }

    // ==========================================
    // CÁC HÀM XỬ LÝ ĐĂNG KÝ / ĐĂNG NHẬP
    // ==========================================
    
    @Override
    public NguoiDung findByTenDangNhap(String tenDangNhap) {
        return repo.findByTenDangNhap(tenDangNhap);
    }

    @Override
    public NguoiDung checkLogin(String tenDangNhap, String matKhau) {
        NguoiDung nd = repo.findByTenDangNhap(tenDangNhap);
        if (nd != null && nd.getMatKhau().equals(matKhau)) {
            return nd;
        }
        return null;
    }

    // ==========================================
    // HÀM MỚI THÊM ĐỂ SỬA LỖI XÓA Ở CONTROLLER
    // ==========================================
    @Override
    public void delete(Long id) {
        // Gọi lệnh xóa thẳng từ Repository thông qua biến 'repo'
        repo.deleteById(id);
    }
}