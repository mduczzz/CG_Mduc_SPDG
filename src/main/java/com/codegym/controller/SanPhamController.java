package com.codegym.controller;

import com.codegym.model.SanPham;
import com.codegym.service.SanPhamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/san-pham")
public class SanPhamController {

    @Autowired
    private SanPhamService sanPhamService;

    @GetMapping("")
    public String listProducts(Model model,
                               @RequestParam(name = "name", required = false, defaultValue = "") String name,
                               @RequestParam(name = "price", required = false) Double price,
                               @RequestParam(name = "loaiSpId", required = false) Long loaiSpId,
                               @RequestParam(name = "page", defaultValue = "0") int page) {

        Pageable pageable = PageRequest.of(page, 5);
        Page<SanPham> productPage = sanPhamService.search(name, price, loaiSpId, pageable);

        model.addAttribute("productPage", productPage);
        model.addAttribute("categories", sanPhamService.findAllCategories());
        model.addAttribute("name", name);
        model.addAttribute("price", price);
        model.addAttribute("loaiSpId", loaiSpId);

        return "product/list";
    }

    @GetMapping("/them-moi")
    public String showCreateForm(Model model) {
        SanPham sanPham = new SanPham();
        sanPham.setStatus("Chờ duyệt"); // Gán mặc định trạng thái ngay khi khởi tạo
        model.addAttribute("sanPham", sanPham);
        model.addAttribute("categories", sanPhamService.findAllCategories());
        return "product/create";
    }

    @PostMapping("/luu")
    public String saveProduct(@Valid @ModelAttribute("sanPham") SanPham sanPham,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", sanPhamService.findAllCategories());
            return "product/create";
        }
        sanPhamService.save(sanPham);
        redirectAttributes.addFlashAttribute("message", "Thêm mới sản phẩm thành công!");
        return "redirect:/san-pham";
    }

    @PostMapping("/xoa")
    public String deleteProducts(@RequestParam("selectedIds") List<Long> ids, RedirectAttributes redirectAttributes) {
        if (ids != null && !ids.isEmpty()) {
            sanPhamService.deleteByIds(ids);
            redirectAttributes.addFlashAttribute("message", "Đã xóa thành công các sản phẩm đã chọn!");
        }
        return "redirect:/san-pham";
    }
}