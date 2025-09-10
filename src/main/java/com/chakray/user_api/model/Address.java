package com.chakray.user_api.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class Address {

    @Schema(description = "ID de la dirección", example = "1", required = true)
    private Long id;
    @Schema(description = "Nombre de la dirección", example = "Casa", required = true)
    private String name;
    @Schema(description = "Calle de la dirección", example = "Av. Siempre Viva 742", required = true)
    private String street;
    @Schema(description = "Código de país de la dirección", example = "MX", required = true)
    private String countryCode;

    public Address() {
    }

    public Address(Long id, String name, String street, String countryCode) {
        this.id = id;
        this.name = name;
        this.street = street;
        this.countryCode = countryCode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStreet() {
        return street;
    }

    public String getCountryCode() {
        return countryCode;
    }

    @Override
    public String toString() {
        return "Address [id=" + id + ", name=" + name + ", street=" + street + ", countryCode=" + countryCode + "]";
    }
}
