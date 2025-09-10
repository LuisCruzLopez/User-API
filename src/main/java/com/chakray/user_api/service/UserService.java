package com.chakray.user_api.service;

import java.util.List;
import java.util.UUID;

import com.chakray.user_api.model.User;

public interface UserService {

    List<User> getUserSortBy(String sortBy);

    List<User> getUsersByFiltered(String filter);

    User getUserById(UUID id);

    User getUserByTaxId(String taxId);

    User createUser(User user);

    User updateUser(UUID id, User user);

    boolean deleteUser(UUID id);

    boolean validateUserCredentials(String taxId, String password);

    boolean existsByTaxId(String taxId);
}
