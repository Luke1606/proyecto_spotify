package com.javeriana.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import com.javeriana.exception.AlreadyExistException;
import com.javeriana.exception.FunctionNotAccessibleException;
import com.javeriana.exception.NotFoundException;

public abstract class Customer implements Serializable
{
    private static final long serialVersionUID = 1L;
    private String id;
    private String username;
    private String password;
    private String name;
    private String lastName;
    private int age;
    private Set<Creator> followedCreators;

    public Customer(String id, String username, String password, String name, String lastName, int age) 
    {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.followedCreators = new HashSet<>();
    }

    public Customer(String id, String username, String password, String name, String lastName, int age, Set<Creator> followedCreators) 
    {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.followedCreators = followedCreators;
    }

    public String getId() 
    {
        return id;
    }

    public String getUsername() 
    {
        return username;
    }

    public String getPassword() 
    {
        return password;
    }

    public String getName() 
    {
        return name;
    }

    public String getLastName() 
    {
        return lastName;
    }

    public void setLastName(String lastName) 
    {
        this.lastName = lastName;
    }
    
    public int getAge() 
    {
        return age;
    }

    public void setAge(int age) 
    {
        this.age = age;
    }    

    public void followCreator(Creator creator) throws AlreadyExistException, NotFoundException
    {
        if (!isFollowingCreator(creator)) {
            followedCreators.add(creator);
        } else {
            throw new AlreadyExistException("Ya sigues al creador de id: " + creator);
        }
    }

    public void unfollowCreator(Creator creator) throws NotFoundException
    {
        if (isFollowingCreator(creator)) {
            followedCreators.remove(creator);
        } else {
            throw new NotFoundException("No sigues al creador con id: " + creator.getId());
        }
    }

    public boolean isFollowingCreator(Creator creator) 
    {
        return followedCreators.contains(creator) ;
    }

    public Set<Creator> getFollowedCreators() 
    {
        return followedCreators;
    }

    public abstract void addPlaylist(Playlist playlist) throws FunctionNotAccessibleException;

    public abstract void removePlaylist(Playlist playlist) throws NotFoundException;

    public abstract void addContentToPlaylist(Playlist playlist, Content content) throws FunctionNotAccessibleException, NotFoundException;

    public abstract void removeContentFromPlaylist(Playlist playlist, Content content) throws NotFoundException;

    public abstract Set<Playlist> getPlaylists();

    public abstract String getType();

    @Override
    public String toString() {
        return "Nombre de usuario: " + this.username;
    }
}