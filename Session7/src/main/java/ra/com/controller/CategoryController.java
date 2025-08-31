package ra.com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.model.Category;
import ra.com.service.CategoryService;

import java.util.List;

@Controller
@RequestMapping("/CategoryController")

public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/findAll")
    public String findAllCategory(Model model) {
        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);
        return "listCategories";
    }

    @GetMapping("/initAdd")
    public String initAddCategory(Model model) {
        Category category = new Category();
        model.addAttribute("category", category);
        return "addCategory";
    }

    @PostMapping("/addCategory")
    public String addCategory(Category category) {
        boolean result = categoryService.save(category);
        if (result) {
            return "redirect:/CategoryController/findAll";
        } else {
            return "fail";
        }
    }

    @GetMapping("/initUpdate")
    public String initUpdate (Model model, Long cateId) {
        Category category = categoryService.findById(cateId);
        model.addAttribute("category", category);
        return "updateCategory";
    }

    @PostMapping ("/updateCategory")
    public String updateCategory(Category category) {
        boolean result = categoryService.update(category);
        if (result) {
            return "redirect:/CategoryController/findAll";
        } else {
            return "fail";
        }
    }

    @GetMapping ("/deleteCategory")
    public String deleteCategory(Long cateId) {
        boolean result = categoryService.delete(cateId);
        if (result) {
            return "redirect:/CategoryController/findAll";
        } else {
            return "fail";
        }
    }
}
