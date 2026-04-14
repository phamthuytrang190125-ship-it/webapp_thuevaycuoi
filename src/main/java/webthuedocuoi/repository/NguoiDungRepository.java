package webthuedocuoi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import webthuedocuoi.model.NguoiDung;

public interface NguoiDungRepository extends JpaRepository<NguoiDung, Long> {
	// Dòng này giúp Spring Boot tự động viết câu lệnh SQL tìm user theo tên
    NguoiDung findByTenDangNhap(String tenDangNhap);
}