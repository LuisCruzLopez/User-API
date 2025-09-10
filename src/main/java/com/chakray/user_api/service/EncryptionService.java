package com.chakray.user_api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.security.crypto.keygen.KeyGenerators;
import org.springframework.stereotype.Service;

@Service
public class EncryptionService {

    private final String password;
    private final String salt;

    public EncryptionService(@Value("${encryption.master:password}") String password) {
        this.password = password;
        this.salt = KeyGenerators.string().generateKey();
    }

    public String encrypt(String text) {
        TextEncryptor encryptor = Encryptors.text(password, salt);
        return encryptor.encrypt(text);
    }

}
