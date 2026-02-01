package com.javeriana.model;

public class Author extends Creator
{
    public Author(String id, String name) 
    {
        super(id, name);
    }

    @Override
    public String getType()
    {
        return "Autor";
    }
}
