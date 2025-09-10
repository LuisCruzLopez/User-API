package com.chakray.user_api.model;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class User {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UUID id;
    @Schema(description = "Email del usuario", example = "usuario@ejemplo.com", required = true)
    private String email;
    @Schema(description = "Nombre del usuario", example = "Usuario Ejemplo", required = true)
    private String name;
    @Schema(description = "Número de teléfono del usuario", example = "1234567890", required = true)
    private String phone;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Schema(description = "Contraseña del usuario", example = "password123", required = true)
    private String password;
    @Schema(description = "Identificación fiscal del usuario", example = "AARR990101XXX", required = true)
    private String tax_id;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String created_at;
    @Schema(description = "Direcciones del usuario")
    private List<Address> addresses;

    public User() {
    }

    public User(UUID id, String email, String name, String phone, String password, String tax_id, String created_at,
            List<Address> addresses) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
        this.tax_id = tax_id;
        this.created_at = created_at;
        this.addresses = addresses;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setTax_id(String tax_id) {
        this.tax_id = tax_id;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getPassword() {
        return password;
    }

    public String getTax_id() {
        return tax_id;
    }

    public String getCreated_at() {
        return created_at;
    }

    public List<Address> getAddresses() {
        return addresses;
    }

    public String toString() {
        return "User [id=" + id + ", email=" + email + ", name=" + name + ", phone=" + phone + ", password=" + password
                + ", tax_id=" + tax_id + ", created_at=" + created_at + ", addresses=" + addresses + "]";
    }

}
