package com.wifi.admin.repository;

import com.wifi.admin.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Component
public class AppUserRepository {
    private final JdbcTemplate jdbc;

    public AppUserRepository(final JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void createTable() {
        jdbc.update("""
            CREATE TABLE IF NOT EXISTS USERS (
                ID INTEGER PRIMARY KEY AUTOINCREMENT,
                USERNAME TEXT UNIQUE NOT NULL,
                PASSWORD TEXT NOT NULL
            )
        """);
    }

    public void createUser(User user) {
        jdbc.update("INSERT INTO USERS (USERNAME, PASSWORD) VALUES (?, ?)",
                user.getUsername(), user.getPassword());
    }

    public void updateUser(User user) {
        jdbc.update("UPDATE USERS SET USERNAME=?, PASSWORD=? WHERE ID=?",
                user.getUsername(), user.getPassword(), user.getId());
    }

    public void deleteUser(int id) {
        jdbc.update("DELETE FROM USERS WHERE ID=?", id);
    }

    public List<User> findAll() {
        return jdbc.query("SELECT * FROM USERS",
                (rs, n) -> new User(
                        rs.getInt("ID"),
                        rs.getString("USERNAME"),
                        rs.getString("PASSWORD")));
    }

    public User findByUsername(String username) {
        List<User> list = jdbc.query("SELECT * FROM USERS WHERE USERNAME = ?",
                (rs, n) -> new User(
                        rs.getInt("ID"),
                        rs.getString("USERNAME"),
                        rs.getString("PASSWORD")),
                username);
        return list.isEmpty() ? null : list.get(0);
    }
}
