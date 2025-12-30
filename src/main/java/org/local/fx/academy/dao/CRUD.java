package org.local.fx.academy.dao;

import java.util.List;
import java.util.Optional;

public interface CRUD<T, PK> {

    // Create
    void save(T t);

    // Read
    Optional<T> findById(PK id);
    List<T> findAll();

    // Update
    void update(T t);

    // Delete
    void delete(PK id);
}