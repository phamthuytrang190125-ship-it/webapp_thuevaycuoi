package webthuedocuoi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import webthuedocuoi.model.SanPham;
import webthuedocuoi.model.NguoiDung;
import webthuedocuoi.model.DonDatLich;
import webthuedocuoi.model.ChiTietDatLich;
import webthuedocuoi.repository.SanPhamRepository;
import webthuedocuoi.repository.DonDatLichRepository;
import webthuedocuoi.repository.ChiTietDatLichRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Autowired
    private DonDatLichRepository donDatLichRepository;

    @Autowired
    private ChiTietDatLichRepository chiTietDatLichRepository;

    // 1. Thêm váy cưới vào giỏ hàng
    @PostMapping("/add")
    public String addToCart(@RequestParam("maSP") Long maSP, HttpSession session) {
        Set<Long> cart = (Set<Long>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashSet<>();
        }

        cart.add(maSP);
        session.setAttribute("cart", cart);
        
        return "redirect:/cart/view"; 
    }

    // 2. Hiển thị trang giỏ hàng
    @GetMapping("/view")
    public String viewCart(HttpSession session, Model model) {
        Set<Long> cart = (Set<Long>) session.getAttribute("cart");
        List<SanPham> detailCart = new ArrayList<>();
        BigDecimal tongTien = BigDecimal.ZERO; 

        if (cart != null && !cart.isEmpty()) {
            for (Long id : cart) {
                SanPham sp = sanPhamRepository.findById(id).orElse(null);
                if (sp != null) {
                    detailCart.add(sp);
                    if (sp.getGiaThue() != null) {
                        tongTien = tongTien.add(sp.getGiaThue());
                    }
                }
            }
        }

        model.addAttribute("cartItems", detailCart);
        model.addAttribute("total", tongTien);
        return "cart"; 
    }

    // 3. Xóa váy khỏi giỏ
    @GetMapping("/remove")
    public String removeFromCart(@RequestParam("maSP") Long maSP, HttpSession session) {
        Set<Long> cart = (Set<Long>) session.getAttribute("cart");
        if (cart != null) {
            cart.remove(maSP);
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart/view";
    }

    // 4. CHỨC NĂNG MỚI: XỬ LÝ CHỐT ĐƠN ĐẶT LỊCH
    // Thêm @Transactional: Nếu có bất kỳ lỗi nào xảy ra ở DB, toàn bộ thao tác sẽ bị hủy (Rollback) để bảo vệ dữ liệu.
    @PostMapping("/checkout")
    @Transactional 
    public String checkout(
            // Thêm @DateTimeFormat để Spring Boot tự động ép kiểu dữ liệu từ form HTML sang LocalDate
            @RequestParam("ngayBatDauThue") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate ngayBatDauThue,
            @RequestParam("ngayKetThucThue") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate ngayKetThucThue,
            HttpSession session) {
        
        // 1. Bắt buộc đăng nhập
        NguoiDung userLogged = (NguoiDung) session.getAttribute("userLogged");
        if (userLogged == null) {
            return "redirect:/login"; 
        }

        // 2. Kiểm tra giỏ hàng
        Set<Long> cart = (Set<Long>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart/view";
        }

        // 3. Tính tổng tiền và lấy ds váy
        BigDecimal tongTien = BigDecimal.ZERO;
        List<SanPham> selectedProducts = new ArrayList<>();
        for (Long id : cart) {
            SanPham sp = sanPhamRepository.findById(id).orElse(null);
            if (sp != null) {
                selectedProducts.add(sp);
                tongTien = tongTien.add(sp.getGiaThue());
            }
        }

        // 4. Tạo Đơn Đặt Lịch chính
        DonDatLich don = new DonDatLich();
        don.setMaND(userLogged.getMaND());
        don.setNgayBatDauThue(ngayBatDauThue);
        don.setNgayKetThucThue(ngayKetThucThue);
        don.setTongTien(tongTien);
        don.setTrangThaiDonHang("PENDING"); 
        
        donDatLichRepository.save(don); 

        // 5. Lưu Chi Tiết Đặt Lịch
        for (SanPham sp : selectedProducts) {
            ChiTietDatLich ct = new ChiTietDatLich();
            ct.setMaDH(don.getMaDH());
            ct.setMaSP(sp.getMaSP());
            ct.setGiaThueLucDau(sp.getGiaThue());
            chiTietDatLichRepository.save(ct);
        }

        // 6. Xóa giỏ hàng
        session.removeAttribute("cart");

        // 7. Đá về trang chủ kèm theo một biến báo thành công trên URL
        return "redirect:/Home?bookingSuccess=true";
    }
}