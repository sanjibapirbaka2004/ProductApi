package Product.PRODUCTAPI.CONTROLLER;

import Product.PRODUCTAPI.MODEL.Product;
import Product.PRODUCTAPI.SERVICE.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {
    @Autowired
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.Add(p);
    }

    @GetMapping
    public List<Product> all() {
        return service.get();
    }







}
