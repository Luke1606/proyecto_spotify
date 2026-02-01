package com.javeriana.model;

import java.util.UUID;

public class User {
    private UUID id;
    private String username;
    private String password;
    private String name;
    private String lastName;
    private int age;

    public User(UUID id, String username, String password, String name, String lastName, int age) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.lastName = lastName;
        this.age = age;
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() { return name; }
}