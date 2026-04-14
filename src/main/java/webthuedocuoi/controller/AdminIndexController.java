package webthuedocuoi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminIndexController {

    @GetMapping({"", "/", "/index", "/Home"})
    public String adminIndex() {
        // Trỏ về trang chủ của giao diện quản trị viên
        return "admin/index";
    }
}