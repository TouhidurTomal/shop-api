package com.tomal.shopapi.product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.net.URI;

@RestController
@RequestMapping("/api/v1/products")

public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) {
        this.service = service;
    }
    public record CountResponse(int count) {}
    @GetMapping
    public List<ProductResponse> getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable long id){
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/count")
    public CountResponse Count(){
        return new CountResponse(service.getAll().size());
    }
    @GetMapping("/search")
    public List<ProductResponse> search(@RequestParam String name){
        return service.search(name);
    }
    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request){
        ProductResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/products/" + created.id()))
                .body(created);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@PathVariable long id, @RequestBody ProductRequest request) {
        return service.update(id,request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  delete(@PathVariable long id){
        if (service.delete(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse> updatePrice(@PathVariable long id, @RequestBody PriceUpdateRequest request) {
        return service.updatePrice(id,request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}
