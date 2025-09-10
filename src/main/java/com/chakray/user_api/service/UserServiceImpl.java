package com.chakray.user_api.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.chakray.user_api.model.User;
import com.chakray.user_api.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private EncryptionService encryptionService;
    private ValidationService validationService;

    public UserServiceImpl(UserRepository userRepository, EncryptionService encryptionService,
            ValidationService validationService) {
        this.userRepository = userRepository;
        this.encryptionService = encryptionService;
        this.validationService = validationService;
    }

    @Override
    public List<User> getUserSortBy(String sortBy) {
        if (sortBy == null || sortBy.isEmpty()) {
            return userRepository.findAll();
        }
        List<User> userList = userRepository.findAll();

        switch (sortBy) {
            case "email":
                userList.sort(Comparator.comparing(User::getEmail));
                break;
            case "name":
                userList.sort(Comparator.comparing(User::getName));
                break;
            case "phone":
                userList.sort(Comparator.comparing(User::getPhone));
                break;
            case "tax_id":
                userList.sort(Comparator.comparing(User::getTax_id));
                break;
            case "created_at":
                userList.sort(Comparator.comparing(User::getCreated_at));
                break;
            case "id":
                userList.sort(Comparator.comparing(User::getId));
                break;
            default:
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid: " + sortBy);
        }

        return userList;
    }

    @Override
    public List<User> getUsersByFiltered(String filter) {

        if (filter == null || filter.isEmpty()) {
            return userRepository.findAll();
        }

        String[] parts = filter.split("\\+| ");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid format: " + filter);
        }
        String attribute = parts[0];
        String operator = parts[1];
        String value = parts[2];
        List<User> userList = new ArrayList<>(userRepository.findAll());

        return userList.stream().filter(user -> matchFilter(user, attribute, operator, value))
                .collect(Collectors.toList());
    }

    private boolean matchFilter(User user, String attribute, String operator, String value) {
        String userValue;

        switch (attribute) {
            case "email":
                userValue = user.getEmail();
                break;
            case "name":
                userValue = user.getName();
                break;
            case "phone":
                userValue = user.getPhone();
                break;
            case "tax_id":
                userValue = user.getTax_id();
                break;
            case "created_at":
                userValue = user.getCreated_at();
                break;
            default:
                return false;
        }

        switch (operator.toLowerCase()) {
            case "co":
                return userValue.toLowerCase().contains(value.toLowerCase());
            case "sw":
                return userValue.toLowerCase().startsWith(value.toLowerCase());
            case "ew":
                return userValue.toLowerCase().endsWith(value.toLowerCase());
            case "eq":
                return userValue.equalsIgnoreCase(value);
            default:
                return false;
        }
    }

    @Override
    public User getUserById(UUID id) {
        Optional<User> userOpt = userRepository.findById(id);
        return userOpt.orElse(null);
    }

    @Override
    public User getUserByTaxId(String taxId) {
        Optional<User> user = userRepository.findByTaxId(taxId);
        return user.orElse(null);
    }

    @Override
    public User createUser(User user) {
        if (!validationService.isValidTaxId(user.getTax_id())) {
            throw new IllegalArgumentException("Invalid Tax ID format");
        }

        if (!validationService.isValidPhoneNumber(user.getPhone())) {
            throw new IllegalArgumentException("Invalid phone number format");
        }

        if (userRepository.existsByTaxId(user.getTax_id())) {
            throw new IllegalArgumentException("Tax ID must be unique");
        }

        user.setId(UUID.randomUUID());
        user.setCreated_at(userRepository.getCurrentDateTimeInMadagascar());
        String encryptedPassword = encryptionService.encrypt(user.getPassword());
        user.setPassword(encryptedPassword);
        return userRepository.save(user);
    }

    @Override
    public User updateUser(UUID id, User user) {
        User existingUser = getUserById(id);
        if (existingUser == null) {
            throw new IllegalArgumentException("User not found with ID: " + id);
        }

        if (user.getTax_id() != null && !user.getTax_id().equals(existingUser.getTax_id())) {
            if (!validationService.isValidTaxId(user.getTax_id())) {
                throw new IllegalArgumentException("Invalid Tax ID format");
            }
            if (userRepository.existsByTaxId(user.getTax_id())) {
                throw new IllegalArgumentException("Tax ID must be unique");
            }
        }

        if (user.getPhone() != null && !validationService.isValidPhoneNumber(user.getPhone())) {
            throw new IllegalArgumentException("Invalid phone number format");
        }

        if (user.getName() != null) {
            existingUser.setName(user.getName());
        }
        if (user.getEmail() != null) {
            existingUser.setEmail(user.getEmail());
        }
        if (user.getPhone() != null) {
            existingUser.setPhone(user.getPhone());
        }
        if (user.getPassword() != null) {
            String encryptedPassword = encryptionService.encrypt(user.getPassword());
            existingUser.setPassword(encryptedPassword);
        }
        if (user.getTax_id() != null) {
            existingUser.setTax_id(user.getTax_id());
        }
        if (user.getAddresses() != null) {
            existingUser.setAddresses(user.getAddresses());
        }

        return userRepository.update(existingUser);
    }

    @Override
    public boolean deleteUser(UUID id) {
        return userRepository.deleteById(id);
    }

    @Override
    public boolean validateUserCredentials(String taxId, String password) {
        User user = getUserByTaxId(taxId);
        if (user == null) {
            return false;
        }
        String decryptedPassword = encryptionService.encrypt(user.getPassword());
        return decryptedPassword.equals(password);
    }

    @Override
    public boolean existsByTaxId(String taxId) {
        return userRepository.existsByTaxId(taxId);
    }

}
