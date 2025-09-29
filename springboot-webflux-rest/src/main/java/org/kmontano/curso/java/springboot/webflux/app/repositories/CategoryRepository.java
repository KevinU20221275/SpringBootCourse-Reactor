package org.kmontano.curso.java.springboot.webflux.app.repositories;

import org.kmontano.curso.java.springboot.webflux.app.models.Category;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CategoryRepository extends ReactiveMongoRepository<Category, String> {
}
