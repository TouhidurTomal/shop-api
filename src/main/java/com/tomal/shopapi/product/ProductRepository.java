package com.tomal.shopapi.product;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
@Repository

public class ProductRepository {
    private final List <Product> products = new ArrayList<>(List.of(
            new Product(1, "Rice 5kg", 420),
            new Product(2, "Soybean Oil", 340),
            new Product(3, "Samsung Galaxy", 999),
            new Product(4, "Samsung Duo", 599)

    ));
    private final AtomicLong nextId = new AtomicLong(5);
    public List<Product> findAll() {
        return products;
    }
    public Optional<Product> findById(long id) {
        return products.stream()
                .filter(p -> p.id() == id)
                .findFirst();
    }
    public Product save(String name, int price) {
        Product product = new Product(nextId.getAndIncrement(), name, price);
        products.add(product);
        return product;
    }
    public Optional<Product> update(long id, String name, int price) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).id() == id) {
                Product update = new Product(id, name, price);
                products.set(i, update);
                return Optional.of(update);
            }
        }
        return Optional.empty();
    }
    public boolean deleteById(long id) {
        return products.removeIf(p -> p.id() == id);
    }
    public Optional<Product> updatePrice(long id, int price) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).id() == id) {
                Product update = new Product(id, products.get(i).name(),price);
                products.set(i, update);
                return Optional.of(update);
            }
        }
        return Optional.empty();
    }
}
