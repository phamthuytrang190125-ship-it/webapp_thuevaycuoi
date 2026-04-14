package webthuedocuoi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;
import java.util.stream.Collectors;

import webthuedocuoi.model.NguoiDung;
import webthuedocuoi.services.NguoiDungService;

@Controller
public class AdminUserController {

    @Autowired
    private NguoiDungService nguoiDungService;

    // 1. Mở trang Danh sách Người dùng
    @GetMapping("/admin/user")
    public String danhSachNguoiDung(Model model) {
        model.addAttribute("dsNguoiDung", nguoiDungService.getAll());
        return "admin/nguoidung/user"; // Trỏ đúng về file HTML bạn vừa tạo
    }

    // 2. Chức năng Xóa người dùng
    @GetMapping("/admin/user-delete/{id}")
    public String xoaNguoiDung(@PathVariable Long id) {
    	nguoiDungService.delete(id);
        return "redirect:/admin/user";
    }

    // 3. Hàm tìm kiếm (Hồi nãy tui để tạm ở IndexController, giờ dời qua đây cho đúng chuẩn)
    @PostMapping("/admin/user-search")
    public String timKiemNguoiDung(@RequestParam("txtSearch") String txtSearch, Model model, HttpSession session) {
        // Lấy danh sách và lọc
        List<NguoiDung> tatCa = nguoiDungService.getAll(); 
        List<NguoiDung> ketQua = tatCa.stream()
            .filter(nd -> nd.getTenDangNhap().toLowerCase().contains(txtSearch.toLowerCase()) || 
                          nd.getHoTen().toLowerCase().contains(txtSearch.toLowerCase()))
            .collect(Collectors.toList());

        model.addAttribute("dsNguoiDung", ketQua);
        return "admin/nguoidung/user";
    }
}