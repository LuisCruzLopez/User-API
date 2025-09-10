package com.chakray.user_api.repository;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.chakray.user_api.model.Address;
import com.chakray.user_api.model.User;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private Map<UUID, User> users = new LinkedHashMap<>();
    private static final ZoneId MADAGASCAR_ZONE = ZoneId.of("Indian/Antananarivo");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public UserRepositoryImpl() {
        initializeData();
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public Optional<User> findByTaxId(String taxId) {
        return users.values().stream().filter(user -> user.getTax_id().equals(taxId)).findFirst();
    }

    @Override
    public List<User> findByEmail(String email) {
        return users.values().stream().filter(user -> user.getEmail().equals(email)).toList();
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(UUID.randomUUID());
        }

        user.setCreated_at(getCurrentDateTimeInMadagascar());
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public User update(User user) {
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public boolean deleteById(UUID id) {
        return users.remove(id) != null;
    }

    @Override
    public boolean existsByTaxId(String id) {
        return users.values().stream().anyMatch(user -> user.getTax_id().equalsIgnoreCase(id));
    }

    @Override
    public void initializeData() {
        List<Address> addresses1 = Arrays.asList(new Address(1L, "workaddress", "street No. 1", "UK"),
                new Address(2L, "homeaddress", "street No. 2", "AU"));
        List<Address> addresses2 = Arrays.asList(new Address(3L, "Casa", "Soledad", "MX"));
        List<Address> addresses3 = Arrays.asList(new Address(4L, "Casa", "La Plata", "AR"),
                new Address(5L, "Vacation", "654 Beach Ave", "US"));

        User user1 = new User(UUID.randomUUID(), "user1@mail.com", "user", "5555555555", "password1",
                "AARR990101XXX", getCurrentDateTimeInMadagascar(), addresses1);
        User user2 = new User(UUID.randomUUID(), "company@mail.com", "Juan Lopez", "+12255555556", "password2",
                "ZZRR990102XXX", "01-02-2024 00:00:00", addresses2);
        User user3 = new User(UUID.randomUUID(), "user3@mail.com", "Pedro", "+19555555557", "password3",
                "CCRR990103XXX", "01-03-2024 00:00:00", addresses3);

        users.put(user1.getId(), user1);
        users.put(user2.getId(), user2);
        users.put(user3.getId(), user3);
    }

    @Override
    public String getCurrentDateTimeInMadagascar() {
        return ZonedDateTime.now(MADAGASCAR_ZONE).format(DATE_FORMATTER);
    }

}
