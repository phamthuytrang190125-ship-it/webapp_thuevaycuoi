package webthuedocuoi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import webthuedocuoi.model.ChiTietDatLich;

public interface ChiTietDatLichRepository extends JpaRepository<ChiTietDatLich, Long> {
    
    // Thêm hàm này để Controller gọi không bị báo đỏ
    List<ChiTietDatLich> findByMaDH(Long maDH);
    
}