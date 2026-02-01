package com.javeriana.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import com.javeriana.interfaces.Playable;

public abstract class Content implements Playable, Serializable
{        
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private int duration;
    private Set<Creator> creators;

    public Content(String id, String name, int duration) 
    {
        this.id = id;
        this.name = name;
        this.duration = duration;
        creators = new HashSet<>();
    }

    public Content(String id, String name, int durationInSeconds, Set<Creator> creators) 
    {
        this.id = id;
        this.name = name;
        this.duration = durationInSeconds;
        this.creators = creators;
    }

    public boolean hasCreator(Creator creator) 
    {
        for (Creator actualCreator : this.creators) {
            if (actualCreator.equals(creator)) {
                return true;
            }
        }
        return false;
    }

    public String getId() 
    {
        return id;
    }

    public String getName() 
    {
        return name;
    }

    public int getDuration() 
    {
        return duration;
    }
    public Set<Creator> getCreators() 
    { 
        return creators; 
    }

    public void setCreators(Set<Creator> creators) 
    { 
        this.creators = creators; 
    }

    public void addCreator(Creator creator)
    {
        this.creators.add(creator);
    }

    public void addCreator(Set<Creator> creators)
    {
        this.creators.addAll(creators);
    }
    
    public abstract String getType();

    @Override
    public String toString()
    {
        String message = "Nombre: " + this.name + ", duracion: " + this.duration + " " + listCreators();
        return message;
    }

    @Override
    public String play()
    {
        String message = "Reproduciendo " + this.name + " " + listCreators();
        return message;
    }

    public String listCreators()
    {
        String message = "";
        if(!creators.isEmpty()){
            message += " creadores:";
            Set<String> creatorsObj = new HashSet<>();
            for (Creator creator : creators) {
                creatorsObj.add(creator.getName());
            }
            message += creatorsObj.stream()
                .collect(Collectors.joining("; "));
        }
        return message;
    }
}
