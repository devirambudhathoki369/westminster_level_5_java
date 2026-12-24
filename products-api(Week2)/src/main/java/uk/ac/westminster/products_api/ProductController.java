package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",
            description = "Returns every product in the catalogue.")
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.findAll();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found "
                    + "if no product has this id.")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @Operation(summary = "Delete a product by ID",
            description = "Removes the product and responds 200 OK with no body. "
                    + "Responds 404 Not Found if no product has this id.")
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(summary = "Search products by name")
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(summary = "Get summaries of all products")
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }

    // postmapping of a digital product
    @Operation(summary = "Add a new digital product",
            description = "Returns the saved product with 201 Created. "
                    + "Responds 400 Bad Request if a number field is missing.")
    @PostMapping("/products/digital")
    @ResponseStatus(HttpStatus.CREATED)
    public Product createDigitalProduct(@RequestBody DigitalProduct digitalProduct) {
        return productService.addProduct(digitalProduct);
    }

    // postmapping of a physical product
    @Operation(summary = "Add a new physical product",
            description = "Returns the saved product with 201 Created. "
                    + "Responds 400 Bad Request if a number field is missing.")
    @PostMapping("/products/physical")
    @ResponseStatus(HttpStatus.CREATED)
    public Product createPhysicalProduct(@RequestBody PhysicalProduct physicalProduct) {
        return productService.addProduct(physicalProduct);
    }
}
