package com.javeriana.model;

import java.util.HashSet;
import java.util.Set;

import com.javeriana.exception.NotFoundException;

public class PremiumUser extends Customer
{
    private Set<Playlist> playlists;

    public PremiumUser(String id, String username, String password, String name, String lastName, int age) {
        super(id, username, password, name, lastName, age);
        this.playlists = new HashSet<>();
    }

    public PremiumUser(String id, String username, String password, String name, String lastName, int age, Set<Creator> followedCreators) {
        super(id, username, password, name, lastName, age, followedCreators);
        this.playlists = new HashSet<>();
    }

    public PremiumUser(String id, String username, String password, String name, String lastName, int age, Set<Creator> followedCreators, Set<Playlist> playlists) {
        super(id, username, password, name, lastName, age, followedCreators);
        this.playlists = playlists;
    }

    @Override
    public void addPlaylist(Playlist playlist) {
        playlists.add(playlist);
    }

    @Override
    public void removePlaylist(Playlist playlist) throws NotFoundException{
        for (Playlist actualPlaylist : this.playlists) {
            if (actualPlaylist.equals(playlist)){
                this.playlists.remove(playlist);
                return;
            }
        }
        throw new NotFoundException("No esta agregada la playlist con id: " + playlist.getId());
    }


    public void editPlaylist(Playlist playlist, String newName) throws NotFoundException{
        for (Playlist actualPlaylist : this.playlists) {
            if (actualPlaylist.equals(playlist)) {
                playlist.setName(newName);
                return;
            }
        }
        throw new NotFoundException("No esta agregada la playlist con id: " + playlist.getId());
    }
        

    @Override
    public void addContentToPlaylist(Playlist playlist, Content content) throws NotFoundException{
        for (Playlist actualPlaylist : this.playlists) {
            if (actualPlaylist.equals(playlist)) {
                playlist.addContent(content);
                return;
            }
        }
        throw new NotFoundException("No esta agregada la playlist con id: " + playlist.getId());
    }

    @Override
    public void removeContentFromPlaylist(Playlist playlist, Content content) throws NotFoundException{
        for (Playlist actualPlaylist : this.playlists) {
            if (actualPlaylist.equals(playlist)) {
                playlist.removeContent(content);
                return;
            }
        }
        throw new NotFoundException("No esta agregada la playlist con id: " + playlist.getId());
    }

    @Override
    public Set<Playlist> getPlaylists() {
        return playlists;
    }

     @Override 
    public String getType(){
        return "Premium";
    }
}
