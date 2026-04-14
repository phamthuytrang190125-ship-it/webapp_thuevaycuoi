package webthuedocuoi.controller;

import java.util.List;
import java.util.Collections; // Thêm thư viện này để xử lý list rỗng

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Import các class mới chuẩn
import webthuedocuoi.model.SanPham;
import webthuedocuoi.repository.SanPhamRepository;
import webthuedocuoi.services.SanPhamService;

@Controller
@RequestMapping("/product") 
public class ProductController {

    @Autowired
    private SanPhamService sanPhamService;
    
    @Autowired
    private SanPhamRepository sanPhamRepository;

    /**
     * 1. Hiển thị danh sách tất cả váy cưới ra trang chủ
     */
    @GetMapping({"/list", "/all"})
    public String listAllProducts(Model model) {
        // Tùy theo tên hàm trong SanPhamService của bạn, thường là getAll() hoặc findAll()
        List<SanPham> list = sanPhamService.getAll(); 
        model.addAttribute("listTrending", list);
        return "index"; 
    }

    /**
     * 2. Xem chi tiết một chiếc váy cưới
     */
    @GetMapping("/detail/{id}")
    public String productDetail(@PathVariable("id") Long id, Model model) {
        // Dùng findById chuẩn của Spring Data JPA, bỏ cái getProductByMahh cũ đi
        SanPham p = sanPhamRepository.findById(id).orElse(null);
        
        if (p == null) {
            // Đổi đường dẫn về thẳng "/" (Trang chủ) cho an toàn
            return "redirect:/"; 
        }
        
        // Truyền object váy cưới qua cho file HTML
        model.addAttribute("p", p);          
        
        // ---------------------------------------------------------
        // XỬ LÝ ẢNH PHỤ: 
        // Vì Database mới chưa có bảng lưu Ảnh Phụ, nên tui truyền 
        // một List rỗng qua HTML để code bên Thymeleaf (nếu có vòng lặp in ảnh)
        // sẽ không bị lỗi NullPointerException làm sập web.
        // ---------------------------------------------------------
        model.addAttribute("dsAnhPhu", Collections.emptyList()); 
        
        return "product-detail"; 
    }
}