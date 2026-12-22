package com.tomal.shopapi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    public record Product(long id, String name, int price) {}
    private final List<Product> products = List.of(
            new Product(1, "Rice 5kg",420),
            new Product(2,"Soybean Oil", 340),
            new Product(3,"Samsung Galaxy", 340),
            new Product(4,"Samsung Duo", 9940)
    );
    @GetMapping
    public List<Product> getAll() {
        return products;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable long id) {
        return products.stream()
                .filter(p -> p.id() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    public record CountResponse (int count) {}
    @GetMapping("/count")
    public CountResponse count() {
        return new CountResponse(products.size());
    }
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return products.stream()
                .filter(p->p.name().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}

