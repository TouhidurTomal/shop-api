package com.tomal.shopapi.product;

public record ProductResponse (long id, String name, int price){
    public static ProductResponse from(Product product){
        return new ProductResponse(product.id(), product.name(), product.price());
    }
}
