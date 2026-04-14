package webthuedocuoi.services.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import webthuedocuoi.model.SanPham;
import webthuedocuoi.repository.SanPhamRepository;
import webthuedocuoi.services.SanPhamService;

@Service
public class SanPhamServiceImpl implements SanPhamService {

    @Autowired
    private SanPhamRepository repo;

    @Override
    public List<SanPham> getAll() {
        return repo.findAll();
    }

    @Override
    public void save(SanPham sanPham) {
        repo.save(sanPham);
    }

    @Override
    public SanPham getById(Long id) {
        // Trả về sản phẩm nếu có, không có thì trả về null
        return repo.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // --- THÊM HÀM NÀY ĐỂ HẾT LỖI Ở CONTROLLER ---
    @Override
    public List<SanPham> getByMaDM(Integer id) {
        // Gọi hàm findByMaDM đã thêm trong SanPhamRepository
        return repo.findByMaDM(id);
    }
}