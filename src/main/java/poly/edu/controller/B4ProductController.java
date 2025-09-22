package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class B4ProductController {

    // Danh sách sản phẩm lưu tạm trong bộ nhớ
    private List<Product> products = new ArrayList<>();

    @GetMapping("/product/formB4")
    public String form(Model model) {
        Product p = new Product();
        p.setName("Iphone 13");
        p.setPrice(15000);
        model.addAttribute("product", p);
        model.addAttribute("products", products); // thêm danh sách vào model
        return "product/formB4";
    }

    @PostMapping("/product/saveB4")
    public String save(@ModelAttribute Product p, Model model) {
        products.add(p); // thêm sản phẩm mới vào danh sách
        model.addAttribute("products", products); // cập nhật danh sách
        return "product/formB4";
    }
}
