package com.tomal.shopapi.product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
    public List<ProductResponse> getAll(){
        return repository. findAll().stream()
                .map(ProductResponse::from)
                .toList();
    }
    public Optional<ProductResponse> getById(long id){
        return repository.findById(id).map(ProductResponse::from);
    }

    public ProductResponse create(ProductRequest request){
        if (request.name() == null || request.name().isBlank() || request.price() < 0) {
            throw new IllegalArgumentException("Name must not be blank and price must not be negative");
        }
        Product saved = repository.save(request.name(), request.price());
        return ProductResponse.from(saved);
    }
    public Optional<ProductResponse> update(long id, ProductRequest request){
        if (request.name() == null || request.name().isBlank() || request.price() < 0) {
            throw new IllegalArgumentException("Name must not be blank and price must not be negative");
        }
        return repository.update(id, request.name(), request.price())
                .map(ProductResponse::from);
    }
    public boolean delete(long id){
        return repository.deleteById(id);
    }
    public List<ProductResponse> search(String name){
        return repository.findAll().stream()
                .filter(p -> p.name().toLowerCase().contains(name.toLowerCase()))
                .map(ProductResponse::from)
                .toList();
    }
    public Optional<ProductResponse> updatePrice(long id, PriceUpdateRequest request){
        if (request.price() < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        return repository.updatePrice(id, request.price())
                .map(ProductResponse::from);
    }
}
