package org.example.ff.Controller;

import lombok.RequiredArgsConstructor;
import org.example.ff.Entity.Product;
import org.example.ff.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping(path = "/create")
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    @GetMapping(path = "/all")
    public List<Product> getAll() {
        return productService.getAll();
    }

    @GetMapping(path = "/get/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PutMapping(path = "/update/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return productService.update(id, product);
    }

    @DeleteMapping(path = "/delete/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
