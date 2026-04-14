package webthuedocuoi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import webthuedocuoi.model.DonDatLich;
import webthuedocuoi.repository.DonDatLichRepository;
import webthuedocuoi.repository.ChiTietDatLichRepository;

import java.util.Optional;

@Controller
public class DonDatLichController {

    @Autowired
    private DonDatLichRepository donDatLichRepo;

    @Autowired
    private ChiTietDatLichRepository chiTietRepo;

    // 1. Xem danh sách tất cả đơn đặt lịch
    // Tui gắn 2 link luôn, để cái Sidebar (/admin/order) hay link cũ đều chạy được
    @GetMapping({"/admin/order", "/admin/dondatlich/danhsach"})
    public String list(Model model) {
        model.addAttribute("dsDonThue", donDatLichRepo.findAll());
        
        // SỬA LỖI: Trỏ đúng vào thư mục dondatlich. 
        // (Lưu ý: Bạn đặt tên file HTML là gì thì thay chữ "order" bằng chữ đó nha, ví dụ "danhsach")
        return "admin/dondatlich/order"; 
    }

    // 2. Xem chi tiết một đơn
    @GetMapping("/admin/dondatlich/chitiet/{id}")
    public String chiTiet(@PathVariable Long id, Model model) {
        model.addAttribute("dsChiTiet", chiTietRepo.findByMaDH(id));
        model.addAttribute("maDon", id);
        
        Optional<DonDatLich> donThue = donDatLichRepo.findById(id);
        donThue.ifPresent(value -> model.addAttribute("donHang", value));
        
        // SỬA LỖI: Trỏ đúng vào file HTML chi tiết
        return "admin/dondatlich/chitiet";
    }

    // 3. Cập nhật trạng thái đơn hàng
    @GetMapping("/admin/dondatlich/capnhat-trangthai/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<DonDatLich> optionalDon = donDatLichRepo.findById(id);
        if (optionalDon.isPresent()) {
            DonDatLich don = optionalDon.get();
            don.setTrangThaiDonHang(status); 
            donDatLichRepo.save(don);
        }
        // Redirect về trang danh sách mới
        return "redirect:/admin/order";
    }

    // 4. Xóa đơn đặt lịch
    @GetMapping("/admin/dondatlich/xoa/{id}")
    public String delete(@PathVariable Long id) {
        donDatLichRepo.deleteById(id);
        return "redirect:/admin/order";
    }
}