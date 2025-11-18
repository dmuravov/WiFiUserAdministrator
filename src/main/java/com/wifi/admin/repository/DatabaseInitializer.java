package com.wifi.admin.repository;

import com.wifi.admin.service.PasswordService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
@Log4j2
public class DatabaseInitializer {

    private final AppUserRepository repo;
    private final PasswordService passwords;

    public DatabaseInitializer(final AppUserRepository repo, final PasswordService passwords) {
        this.repo = repo;
        this.passwords = passwords;
    }

    @PostConstruct
    public void init() {
        repo.createTable();

        // Create admin user if missing
        if (repo.findByUsername("admin") == null) {
            log.info("Initializing admin user...");
            repo.createUser(
                    new com.wifi.admin.model.User(null,
                            "admin",
                            passwords.hash("admin123"))
            );
        }
    }
}
