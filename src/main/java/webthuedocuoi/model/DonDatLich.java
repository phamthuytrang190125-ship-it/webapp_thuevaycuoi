package webthuedocuoi.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "DONDATLICH")
public class DonDatLich {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaDH")
    private Long maDH;

    @Column(name = "MaND", nullable = false)
    private Long maND;

    @Column(name = "NgayTao", insertable = false, updatable = false)
    private LocalDateTime ngayTao;

    @Column(name = "NgayBatDauThue", nullable = false)
    private LocalDate ngayBatDauThue;

    @Column(name = "NgayKetThucThue", nullable = false)
    private LocalDate ngayKetThucThue;

    @Column(name = "TongTien", nullable = false)
    private BigDecimal tongTien;

    @Column(name = "TrangThaiDonHang")
    private String trangThaiDonHang = "PENDING";

	public Long getMaDH() {
		return maDH;
	}

	public void setMaDH(Long maDH) {
		this.maDH = maDH;
	}

	public Long getMaND() {
		return maND;
	}

	public void setMaND(Long maND) {
		this.maND = maND;
	}

	public LocalDateTime getNgayTao() {
		return ngayTao;
	}

	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}

	public LocalDate getNgayBatDauThue() {
		return ngayBatDauThue;
	}

	public void setNgayBatDauThue(LocalDate ngayBatDauThue) {
		this.ngayBatDauThue = ngayBatDauThue;
	}

	public LocalDate getNgayKetThucThue() {
		return ngayKetThucThue;
	}

	public void setNgayKetThucThue(LocalDate ngayKetThucThue) {
		this.ngayKetThucThue = ngayKetThucThue;
	}

	public BigDecimal getTongTien() {
		return tongTien;
	}

	public void setTongTien(BigDecimal tongTien) {
		this.tongTien = tongTien;
	}

	public String getTrangThaiDonHang() {
		return trangThaiDonHang;
	}

	public void setTrangThaiDonHang(String trangThaiDonHang) {
		this.trangThaiDonHang = trangThaiDonHang;
	}

}