package guvi.com.example.product_catalog.controller;

import guvi.com.example.product_catalog.model.Product;
import guvi.com.example.product_catalog.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    // Dependency Injection via constructor
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Step 1: Main options page
    @GetMapping("")
    public String showMainPage() {
        return "product-index";
    }

    // Step 2: Show Add Product Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    // Handle Form submission and save to Database
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product) {
        productRepository.save(product);
        return "redirect:/products"; // redirects back to selection screen
    }

    // Step 3: Display all products in a tabular format
    @GetMapping("/display")
    public String displayProducts(Model model, @RequestParam(value = "category", required = false) String category) {
        if (category != null && !category.isEmpty()) {
            model.addAttribute("products", productRepository.findByCategory(category));
        } else {
            model.addAttribute("products", productRepository.findAll());
        }
        return "display-products";
    }
}
