package webthuedocuoi.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import webthuedocuoi.model.SanPham;
import webthuedocuoi.repository.SanPhamRepository;
import webthuedocuoi.services.Helper; 
import webthuedocuoi.services.SanPhamService;

@Controller
@RequestMapping("/admin")
public class AdminProductController {

	@Autowired
	private SanPhamService sanPhamService;
    
	@Autowired
	private SanPhamRepository sanPhamRepository;

	/**
	 * 1. Hiển thị danh sách sản phẩm
	 */
	@GetMapping("/product")
	public String product(Model model) {
		List<SanPham> lstSanPham = sanPhamService.getAll(); 
		model.addAttribute("dsSanPham", lstSanPham);
		return "admin/product/product";
	}

	/**
	 * 2. Mở form thêm mới
	 */
	@GetMapping("/product-add")
	public String admin_product_add(Model model) {
		model.addAttribute("sanPham", new SanPham());
		return "admin/product/product-add";
	}

	/**
	 * 3. Xử lý thêm sản phẩm mới
	 */
	@PostMapping("/product-add")
	public String add(@ModelAttribute("sanPham") SanPham sanPham, @RequestParam("hinhanh") MultipartFile f) {
		try {
			if (f != null && !f.isEmpty()) {
				String fileName = Helper.saveFile("src/main/resources/static/images", f, 32);
				sanPham.setHinhAnh("/images/" + fileName); 
			}
			sanPhamService.save(sanPham);
			return "redirect:/admin/product";
		} catch (IOException e) {
			e.printStackTrace();
			return "redirect:/admin/product-add";
		}
	}

	/**
	 * 4. Mở form chỉnh sửa (Đã sửa maSanPham thành maSP)
	 */
	@GetMapping("/product-edit/{maSP}")
	public String admin_product_edit(@PathVariable Long maSP, Model model) {
		SanPham sp = sanPhamRepository.findById(maSP).orElse(null);
		model.addAttribute("sanPham", sp);
		return "admin/product/edit-product";
	}

	/**
	 * 5. Xử lý cập nhật thông tin sản phẩm
	 */
	@PostMapping("/product-edit")
	public String edit_product(@ModelAttribute("sanPham") SanPham sanPham, @RequestParam("hinhanh") MultipartFile f) {
		try {
			if (f != null && !f.isEmpty()) {
				String fileName = Helper.saveFile("src/main/resources/static/images", f, 32);
				sanPham.setHinhAnh("/images/" + fileName);
			} else {
				// ĐÃ SỬA LỖI ĐỎ: Đổi getMaSanPham() thành getMaSP() cho khớp với Entity
				SanPham spCu = sanPhamRepository.findById(sanPham.getMaSP()).orElse(null);
				if (spCu != null) {
					sanPham.setHinhAnh(spCu.getHinhAnh());
				}
			}
			sanPhamService.save(sanPham);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return "redirect:/admin/product";
	}

	/**
	 * 6. Xử lý xóa sản phẩm (Đã sửa maSanPham thành maSP)
	 */
	@GetMapping("/product-delete/{maSP}")
	public String admin_product_delete(@PathVariable Long maSP) {
		sanPhamRepository.deleteById(maSP);
		return "redirect:/admin/product";
	}
}