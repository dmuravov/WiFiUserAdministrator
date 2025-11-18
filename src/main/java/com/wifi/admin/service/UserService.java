package com.wifi.admin.service;

import com.wifi.admin.model.User;
import com.wifi.admin.repository.AppUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final AppUserRepository repo;
    private final PasswordService passwords;

    public UserService(final AppUserRepository repo, final PasswordService passwords) {
        this.repo = repo;
        this.passwords = passwords;
    }

    public boolean authenticate(final String username, final String rawPassword) {
        User user = repo.findByUsername(username);
        return user != null && passwords.matches(rawPassword, user.getPassword());
    }

    public List<User> listUsers() {
        return repo.findAll();
    }

    public void createUser(final String username, final String password) {
        repo.createUser(new User(null, username, passwords.hash(password)));
    }

    public void updateUser(final int id, String username, final String password) {
        repo.updateUser(new User(id, username, passwords.hash(password)));
    }

    public void deleteUser(final int id) {
        repo.deleteUser(id);
    }
}
