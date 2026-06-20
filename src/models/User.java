package model;

public class User {

    private int id;

    private String username;

    private String passwordHash;

    public User() {
    }

    public User(String username,
                String passwordHash) {

        this.username = username;
        this.passwordHash = passwordHash;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}