package com.javeriana.model;

import java.io.Serializable;

public abstract class Creator implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String id;
    private String name;

    public Creator(String id, String name) 
    {
        this.id = id;
        this.name = name;
    }

    public String getId() 
    {
        return id;
    }

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public abstract String getType();

    @Override
    public String toString()
    {
        return "Nombre: " + this.name;
    }
}
