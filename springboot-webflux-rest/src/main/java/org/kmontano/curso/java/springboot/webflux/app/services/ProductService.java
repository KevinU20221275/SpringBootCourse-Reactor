package org.kmontano.curso.java.springboot.webflux.app.services;

import org.kmontano.curso.java.springboot.webflux.app.models.Category;
import org.kmontano.curso.java.springboot.webflux.app.models.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Flux<Product> findAll();
    Mono<Product> findById(String id);
    Mono<Product> save(Product product);
    Mono<Void> delete(Product product);
    Mono<Category> saveCategory(Category category);
}
