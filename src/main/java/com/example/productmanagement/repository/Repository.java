
package com.example.productmanagement.repository;

import com.example.productmanagement.entity.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class Repository {

    @PersistenceContext
    private EntityManager entityManager;

    public Entity save(Entity product) {
        if (product.getId() == null) {
            entityManager.persist(product);
            return product;
        }
        return entityManager.merge(product);
    }

    public List<Entity> findAll() {
        return entityManager
                .createQuery("SELECT p FROM Entity p", Entity.class)
                .getResultList();
    }

    public Optional<Entity> findById(Long id) {
        return Optional.ofNullable(
                entityManager.find(Entity.class, id)
        );
    }

    public void deleteById(Long id) {
        Entity product = entityManager.find(Entity.class, id);

        if (product != null) {
            entityManager.remove(product);
        }
    }
}
