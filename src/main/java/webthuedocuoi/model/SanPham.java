package webthuedocuoi.model;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table(name = "SANPHAM")
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaSP")
    private Long maSP;

    @Column(name = "MaDM", nullable = false)
    private Integer maDM;

    @Column(name = "TenSP", nullable = false)
    private String tenSP;

    @Column(name = "MoTaChiTiet", columnDefinition = "TEXT")
    private String moTaChiTiet;

    @Column(name = "KichThuoc")
    private String kichThuoc;

    @Column(name = "GiaThue", nullable = false)
    private BigDecimal giaThue;

    @Column(name = "TienCoc", nullable = false)
    private BigDecimal tienCoc;

    @Column(name = "HinhAnh")
    private String hinhAnh;

    @Column(name = "TrangThai")
    private String trangThai = "AVAILABLE";

	public Long getMaSP() {
		return maSP;
	}

	public void setMaSP(Long maSP) {
		this.maSP = maSP;
	}

	public Integer getMaDM() {
		return maDM;
	}

	public void setMaDM(Integer maDM) {
		this.maDM = maDM;
	}

	public String getTenSP() {
		return tenSP;
	}

	public void setTenSP(String tenSP) {
		this.tenSP = tenSP;
	}

	public String getMoTaChiTiet() {
		return moTaChiTiet;
	}

	public void setMoTaChiTiet(String moTaChiTiet) {
		this.moTaChiTiet = moTaChiTiet;
	}

	public String getKichThuoc() {
		return kichThuoc;
	}

	public void setKichThuoc(String kichThuoc) {
		this.kichThuoc = kichThuoc;
	}

	public BigDecimal getGiaThue() {
		return giaThue;
	}

	public void setGiaThue(BigDecimal giaThue) {
		this.giaThue = giaThue;
	}

	public BigDecimal getTienCoc() {
		return tienCoc;
	}

	public void setTienCoc(BigDecimal tienCoc) {
		this.tienCoc = tienCoc;
	}

	public String getHinhAnh() {
		return hinhAnh;
	}

	public void setHinhAnh(String hinhAnh) {
		this.hinhAnh = hinhAnh;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

}