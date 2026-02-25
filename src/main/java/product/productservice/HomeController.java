package product.productservice;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class HomeController {

    // Endpoint 1
    @GetMapping
    public List<String> getAllProducts() {
        return List.of("Product A", "Product B", "Product C");
    }

    // Endpoint 2
    @GetMapping("/{id}")
    public String getProductById(@PathVariable String id) {
        return "Product con ID: " + id;
    }
}