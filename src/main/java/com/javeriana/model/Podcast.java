package com.javeriana.model;

import java.util.Set;

public class Podcast extends Content{
    
    public Podcast(String id, String name, int duration) {
        super(id, name, duration);
    }

    
    public Podcast(String id, String name, int durationInSeconds, Set<Creator> creators) {
        super(id, name, durationInSeconds, creators);
    }

    @Override
    public String getType(){
        return "Podcast";
    }

    @Override
    public String toString(){
        String message = this.getType() + " " + super.toString();
        return message;
    }
}
