package com.javeriana.model;
import java.io.Serializable;
import java.util.UUID;

public class Artist implements Serializable {
    private static final long serialVersionUID = 1L;
    private UUID id;
    private String name;

    public Artist(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
