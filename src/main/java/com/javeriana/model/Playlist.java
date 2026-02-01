package com.javeriana.model;

import java.io.Serializable;

import java.util.HashSet;
import java.util.Set;

import javax.swing.text.AbstractDocument.Content;

import com.javeriana.exception.NotFoundException;
import com.javeriana.interfaces.Playable;

public class Playlist implements Serializable, Playable  
{
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private Set<Content> contents;

    public Playlist(String id, String name) {
        this.id = id;
        this.name = name;
        this.contents = new HashSet<>();
    }

    public Playlist(String id, String name, Set<Content> contents) {
        this.id = id;
        this.name = name;
        this.contents = contents;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Set<Content> getContents() {
        return contents;
    }

    public void addContent(Content content) {
        this.contents.add(content);
    }

    public void removeContent(Content content) throws NotFoundException{

        for (Content actualContent : this.contents) {
            if (actualContent.equals(content)) {
                this.contents.remove(content);
                return;
            }
        }    
        throw new NotFoundException("No se encontró la multimedia de id : " + content + " en la playlist.");
    }

    @Override
    public String toString(){
        return "Nombre: " + this.getName();
    }

    @Override
    public String play(){
        String message = "";
        
        if(contents.isEmpty()){
            message += "La playlist esta vacia.";
        }
        else{
            for (Content content : contents)
                message += content.play() + "\n";
        }
        return message;
    }
}
