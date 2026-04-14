package webthuedocuoi.services;

import java.util.List;
import webthuedocuoi.model.SanPham;

public interface SanPhamService {
    List<SanPham> getAll();
    void save(SanPham sanPham);
    SanPham getById(Long id);
    void delete(Long id);
    
    // Thêm dòng này để Controller gọi được
    List<SanPham> getByMaDM(Integer id);
}