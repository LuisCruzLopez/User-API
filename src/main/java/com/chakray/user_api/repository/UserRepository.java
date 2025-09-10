package com.chakray.user_api.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.chakray.user_api.model.User;

public interface UserRepository {

    List<User> findAll();

    Optional<User> findById(UUID id);

    Optional<User> findByTaxId(String taxId);

    List<User> findByEmail(String email);

    User save(User user);

    User update(User user);

    boolean deleteById(UUID id);

    boolean existsByTaxId(String id);

    void initializeData();

    String getCurrentDateTimeInMadagascar();

}
