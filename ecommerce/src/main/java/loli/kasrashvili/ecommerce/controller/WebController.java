package loli.kasrashvili.ecommerce.controller;

import loli.kasrashvili.ecommerce.dto.ProductForm;
import loli.kasrashvili.ecommerce.entity.Product;
import loli.kasrashvili.ecommerce.service.CategoryService;
import loli.kasrashvili.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.StandardCopyOption;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    @Value("${store.name}")
    private String storeName;

    @Value("${store.support-email}")
    private String supportEmail;

    private static final Logger log = LoggerFactory.getLogger(WebController.class);

    private final ProductService productService;
    private final CategoryService categoryService;

    @Value("${app.welcome-message}")
    private String welcomeMessage;

    public WebController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("/")
    public String index(Model model) {
        log.info("Opening home page");
        model.addAttribute("storeName", storeName);
        model.addAttribute("supportEmail", supportEmail);
        model.addAttribute("welcomeMessage", welcomeMessage);
        model.addAttribute("products", productService.findAll());
        return "index";
    }

    @GetMapping("/products/add")
    public String addForm(Model model) {
        model.addAttribute("productForm", new ProductForm());
        model.addAttribute("categories", categoryService.findAll());
        return "add-product";
    }

    @PostMapping("/products/add")
    public String saveProduct(@Valid @ModelAttribute("productForm") ProductForm productForm,
                              BindingResult bindingResult,
                              Model model) throws IOException {

        if (productForm.getImageFile() == null || productForm.getImageFile().isEmpty()) {
            bindingResult.rejectValue("imageFile", "error.productForm", "Please upload a file");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "add-product";
        }

        String fileName = productForm.getImageFile().getOriginalFilename();

        Path uploadPath = Paths.get("src/main/resources/static/images");
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);
        Files.copy(productForm.getImageFile().getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        Product product = new Product();
        product.setName(productForm.getName());
        product.setPrice(productForm.getPrice());
        product.setImageName(fileName);
        product.setCategory(categoryService.findById(productForm.getCategoryId()));

        productService.save(product);

        return "success";
    }
}
