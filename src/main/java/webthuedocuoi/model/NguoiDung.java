package webthuedocuoi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "NGUOIDUNG")
public class NguoiDung {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaND")
    private Long maND;

    @Column(name = "TenDangNhap", unique = true, nullable = false)
    private String tenDangNhap;

    @Column(name = "MatKhau", nullable = false)
    private String matKhau;

    @Column(name = "HoTen", nullable = false)
    private String hoTen;

    @Column(name = "Email", unique = true)
    private String email;

    @Column(name = "SoDienThoai")
    private String soDienThoai;

    @Column(name = "VaiTro")
    private String vaiTro = "CUSTOMER";

	public Long getMaND() {
		return maND;
	}

	public void setMaND(Long maND) {
		this.maND = maND;
	}

	public String getTenDangNhap() {
		return tenDangNhap;
	}

	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}

	public String getMatKhau() {
		return matKhau;
	}

	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSoDienThoai() {
		return soDienThoai;
	}

	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}

	public String getVaiTro() {
		return vaiTro;
	}

	public void setVaiTro(String vaiTro) {
		this.vaiTro = vaiTro;
	}

    
    // BẠN HÃY CLICK CHUỘT PHẢI -> SOURCE -> GENERATE GETTERS AND SETTERS CHO TẤT CẢ BIẾN NHÉ!
}