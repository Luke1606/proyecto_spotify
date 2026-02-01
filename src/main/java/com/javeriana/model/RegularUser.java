package com.javeriana.model;

import java.util.HashSet;
import java.util.Set;

import com.javeriana.exception.FunctionNotAccessibleException;
import com.javeriana.exception.NotFoundException;

public class RegularUser extends Customer  {
    private Playlist playlist;

    public RegularUser(String id, String username, String password, String name, String lastName, int age) {
        super(id, username, password, name, lastName, age);
        this.playlist = null;
    }

    public RegularUser(String id, String username, String password, String name, String lastName, int age, Set<Creator> followedCreators) {
        super(id, username, password, name, lastName, age, followedCreators);
        this.playlist = null;
    }

    public RegularUser(String id, String username, String password, String name, String lastName, int age, Set<Creator> followedCreators, Playlist playlist) {
        super(id, username, password, name, lastName, age);
        this.playlist = playlist;
    }

    @Override
    public void addPlaylist(Playlist playlist) throws FunctionNotAccessibleException{
        if(this.playlist == null){
            this.playlist = playlist;
        }else{
            throw new FunctionNotAccessibleException("No puede agregar mas de una playlist.");
        }
    }

    @Override
    public void removePlaylist(Playlist playlist) throws NotFoundException{
        if (this.playlist.equals(playlist)) {
            this.playlist = null;
        } else {
            throw new NotFoundException("No existe la playlist con id: " + playlist.getId());
        }
    }

    @Override
    public void addContentToPlaylist(Playlist playlist, Content content) throws FunctionNotAccessibleException, NotFoundException {
        if(this.playlist.equals(playlist)) {
            if(playlist.getContents().size() < 10){
                playlist.addContent(content);
                return;
            }else{
                throw new FunctionNotAccessibleException("No puede agregar mas de 10 canciones a la playlist.");
            }
        }
        throw new NotFoundException("No existe la playlist con id: " + playlist.getId());
    }

    @Override
    public void removeContentFromPlaylist(Playlist playlist, Content content) throws NotFoundException{
        if(this.playlist.equals(playlist)) {
            playlist.removeContent(content);
        }
        throw new NotFoundException("No existe la playlist con id: " + playlist.getId());
    }

    @Override
    public Set<Playlist> getPlaylists() {
        Set<Playlist> set = new HashSet<>();
        if(this.playlist != null)
            set.add(this.playlist);
        return set;
    }

    @Override 
    public String getType(){
        return "Regular";
    }
}
