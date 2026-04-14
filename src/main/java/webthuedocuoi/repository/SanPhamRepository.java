package webthuedocuoi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import webthuedocuoi.model.SanPham;

public interface SanPhamRepository extends JpaRepository<SanPham, Long> {
    
    // Thêm dòng này để tìm danh sách sản phẩm theo mã danh mục
    List<SanPham> findByMaDM(Integer maDM);
    
}