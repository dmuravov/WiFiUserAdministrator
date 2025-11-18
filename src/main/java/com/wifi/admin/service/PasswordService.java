package com.wifi.admin.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public String hash(final String raw) {
        return encoder.encode(raw);
    }

    public boolean matches(final String raw, final String hash) {
        return encoder.matches(raw, hash);
    }
}

