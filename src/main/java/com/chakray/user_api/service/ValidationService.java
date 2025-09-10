package com.chakray.user_api.service;

import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    private static final Pattern RFC_PATTERN = Pattern.compile("^([A-ZÑ&]{3,4})?(\\d{6})?([A-Z\\d]{3})?$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(\\+\\d{1,3}[- ]?)?\\d{10}$");

    public boolean isValidTaxId(String taxId) {
        if (taxId == null || taxId.trim().isEmpty()) {
            return false;
        }
        return RFC_PATTERN.matcher(taxId).matches();
    }

    public boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        String cleanedPhone = phone.replaceAll("[\\s\\-\\(\\)]", "");
        if (!PHONE_PATTERN.matcher(cleanedPhone).matches()) {
            return false;
        }

        String digits = cleanedPhone.replaceAll("\\D", "");
        return digits.length() >= 10 && digits.length() <= 13;
    }
}
