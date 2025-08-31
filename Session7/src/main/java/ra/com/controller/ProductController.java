package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.com.model.Category;
import ra.com.model.Product;
import ra.com.service.CategoryService;
import ra.com.service.ProductService;

import java.util.List;

@Controller
@RequestMapping("/ProductController")

public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/findAll")
    public String findAll(Model model, @RequestParam (name="categoryId", required = false) Long categoryId,
        @RequestParam (name="searchProductName", required = false) String searchProductName,
        @RequestParam (name="sort", defaultValue = "ASC", required = false) String sort) {
        List<Product> products = productService.findAll(categoryId, searchProductName, sort);
        List<Category>  categories = categoryService.findAll();
        model.addAttribute("products", products);
        model.addAttribute("categories", categories);
        return "listProduct";
    }

    @GetMapping("/initAddProduct")
    public String initAdd(Model model) {
        Product product = new Product();
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        return "addProduct";
    }

    @PostMapping("/addProduct")
    public String addProduct(Product product, Model model) {
        if (productService.existsProduct(product.getProductName())) {
            model.addAttribute("product", product);
            model.addAttribute("error", "Tên sản phẩm đã tồn tại");
            model.addAttribute("categories", categoryService.findAll());
            return "addProduct";
        } else if (product.getProductName() == null || product.getProductName().equals("")) {
            model.addAttribute("product", product);
            model.addAttribute("error", "Vui lòng không bỏ trống");
            model.addAttribute("categories", categoryService.findAll());
            return "addProduct";
        }
        productService.addProduct(product);
        model.addAttribute("product", product);
        return "redirect:/ProductController/findAll";
    }

    @GetMapping("/initUpdate")
    public String initUpdate(Model model, Long productId) {
        Product product = productService.findById(productId);
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        return "updateProduct";
    }

    @PostMapping("/updateProduct")
    public String updateProduct(Product product, Model model) {
        if (productService.existsProduct(product.getProductName())) {
            model.addAttribute("product", product);
            model.addAttribute("error", "Tên sản phẩm đã tồn tại");
            model.addAttribute("categories", categoryService.findAll());
            return "updateProduct";
        } else if (product.getProductName() == null || product.getProductName().equals("")) {
            model.addAttribute("product", product);
            model.addAttribute("error", "Vui lòng không bỏ trống");
            model.addAttribute("categories", categoryService.findAll());
            return "updateProduct";
        }
        productService.updateProduct(product);
        return "redirect:/ProductController/findAll";
    }

    @GetMapping("/deleteProduct")
        public String deleteProduct (Long productId) {
        boolean result = productService.deleteProduct(productId);
        if (result) {
            return "redirect:/ProductController/findAll";
        } else {
            return "fail";
        }
    }
}
