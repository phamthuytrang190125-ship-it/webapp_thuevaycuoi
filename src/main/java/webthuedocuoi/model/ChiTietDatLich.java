package webthuedocuoi.model;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table(name = "CHITIETDATLICH")
public class ChiTietDatLich {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaChiTiet")
    private Long maChiTiet;

    @Column(name = "MaDH", nullable = false)
    private Long maDH;

    @Column(name = "MaSP", nullable = false)
    private Long maSP;

    @Column(name = "GiaThueLucDau", nullable = false)
    private BigDecimal giaThueLucDau;

	public Long getMaChiTiet() {
		return maChiTiet;
	}

	public void setMaChiTiet(Long maChiTiet) {
		this.maChiTiet = maChiTiet;
	}

	public Long getMaDH() {
		return maDH;
	}

	public void setMaDH(Long maDH) {
		this.maDH = maDH;
	}

	public Long getMaSP() {
		return maSP;
	}

	public void setMaSP(Long maSP) {
		this.maSP = maSP;
	}

	public BigDecimal getGiaThueLucDau() {
		return giaThueLucDau;
	}

	public void setGiaThueLucDau(BigDecimal giaThueLucDau) {
		this.giaThueLucDau = giaThueLucDau;
	}

}