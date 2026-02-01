package com.javeriana.model;

public class Artist extends Creator 
{
    public Artist(String id, String name) 
    {
        super(id, name);
    }

    @Override
    public String getType()
    {
        return "Artista";
    }
}
