package webthuedocuoi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

import webthuedocuoi.model.NguoiDung;
import webthuedocuoi.model.SanPham;
import webthuedocuoi.services.NguoiDungService;
import webthuedocuoi.services.SanPhamService;

@Controller
public class IndexController {

    @Autowired private SanPhamService sanPhamService;
    @Autowired private NguoiDungService nguoiDungService;

    // ==========================================
    // 1. TRANG CHỦ & LỌC THEO DANH MỤC
    // ==========================================
    @GetMapping({"/", "/Home", "/index"})
    public String index(@RequestParam(name = "category", required = false) Integer categoryId, Model model) {
        List<SanPham> list;
        
        if (categoryId != null) {
            // Nếu khách bấm vào menu danh mục
            list = sanPhamService.getByMaDM(categoryId);
        } else {
            // Nếu vào trang chủ bình thường
            list = sanPhamService.getAll();
        }
        
        model.addAttribute("listTrending", list);
        return "index";
    }

    // ==========================================
    // 2. TRANG GIỚI THIỆU
    // ==========================================
    @GetMapping("/gioi-thieu")
    public String gioiThieu() {
        return "gioi-thieu";
    }

    // ==========================================
    // 3. ĐĂNG NHẬP & ĐĂNG KÝ
    // ==========================================
    @GetMapping({"/login", "/register"})
    public String authPage(Model model) {
        model.addAttribute("nguoiDung", new NguoiDung());
        return "Signup"; 
    }

    @PostMapping("/register_process")
    public String registerProcess(@ModelAttribute("nguoiDung") NguoiDung nd, Model model) {
        if (nguoiDungService.findByTenDangNhap(nd.getTenDangNhap()) != null) {
            model.addAttribute("errorReg", "Tên đăng nhập đã tồn tại!");
            model.addAttribute("nguoiDung", nd);
            return "Signup";
        }
        nguoiDungService.save(nd);
        return "redirect:/login?success";
    }

    @PostMapping("/login_process")
    public String loginProcess(@RequestParam("username") String user, 
                               @RequestParam("password") String pass, 
                               HttpSession session, Model model) {
        NguoiDung loggedUser = nguoiDungService.checkLogin(user, pass);
        
        if (loggedUser != null) {
            // Đăng nhập thành công -> Lưu vào Session
            session.setAttribute("userLogged", loggedUser);
            
            // Phân luồng: Admin về trang quản lý, Khách về trang chủ
            if("ADMIN".equals(loggedUser.getVaiTro())) {
                return "redirect:/admin/product";
            }
            return "redirect:/Home";
        }
        
        // Đăng nhập thất bại
        model.addAttribute("error", "Sai tài khoản hoặc mật khẩu!");
        model.addAttribute("nguoiDung", new NguoiDung());
        return "Signup";
    }

    // ==========================================
    // 4. ĐĂNG XUẤT
    // ==========================================
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Xóa sạch session
        return "redirect:/Home";
    }
}