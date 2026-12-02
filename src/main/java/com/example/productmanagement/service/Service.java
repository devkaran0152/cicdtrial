
package com.example.productmanagement.service;

import com.example.productmanagement.entity.Entity;
import com.example.productmanagement.repository.Repository;

import java.util.List;

@org.springframework.stereotype.Service
@org.springframework.transaction.annotation.Transactional
public class Service {

    private final Repository repository;

    public Service(Repository repository) {
        this.repository = repository;
    }

    public Entity create(Entity product) {
        return repository.save(product);
    }

    public List<Entity> getAll() {
        return repository.findAll();
    }

    public Entity getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + id));
    }

    public Entity update(Long id, Entity updatedProduct) {
        Entity existing = getById(id);

        existing.setName(updatedProduct.getName());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());

        return repository.save(existing);
    }

    public void delete(Long id) {
        getById(id);
        repository.deleteById(id);
    }
}
