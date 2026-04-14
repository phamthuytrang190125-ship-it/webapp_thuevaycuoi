package webthuedocuoi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import webthuedocuoi.model.DonDatLich;

public interface DonDatLichRepository extends JpaRepository<DonDatLich, Long> {
}