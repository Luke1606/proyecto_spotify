package com.javeriana.view.menu;

import java.util.Set;

import com.javeriana.controller.ContentController;
import com.javeriana.controller.CustomerController;
import com.javeriana.controller.PlaylistController;
import com.javeriana.model.Playlist;
import com.javeriana.model.Content;

public class PlayListMenu extends Menu{
    
    private static final String defaultPlaylistName = "Default Playlist";

    @Override
    public void showMenu() 
    {
        int option;
        while (true) {
            System.out.println("1. Crear playlist");
            System.out.println("2. Eliminar playlist");
            System.out.println("3. Agregar multimedia a la playlist");
            System.out.println("4. Eliminar multimedia de una playlist");
            System.out.println("5. Mostrar todas las playlists");
            System.out.println("6. Mostrar multimedias de una playlist");
            System.out.println("7. Reproducir una playlist");
            if(CustomerController.isAuthenticatedCustomerPremium())
                System.out.println("8. Renombrar playlist");
            System.out.println("0. Volver al menú principal");

            try {
                option = data.nextInt();
                data.nextLine();
            } catch (Exception e) {
                option = -1;
                data.nextLine();
            }

            switch (option) {
                case 1 : 
                    this.createPlaylist();
                    break;
                case 2 : 
                    this.deletePlaylist();
                    break;
                case 3 : 
                    this.addContentToPlaylist();
                    break;
                case 4 : 
                    this.removeContentFromPlaylist();
                    break;
                case 5 : 
                    this.showPlaylists();
                    break;
                case 6 : 
                    this.showContentInPlaylist();
                    break;
                case 7 :
                    this.playPlaylist();
                    break;
                case 8 :
                    if(CustomerController.isAuthenticatedCustomerPremium()){}
                        renamePlaylist();
                    break;
                case 0 : 
                    System.out.println("Volviendo al menú principal...\n");
                    return;
                default :
                     System.out.println("Opción no válida\n");
                    break;
            }
        }
    }

    private void createPlaylist() {
        System.out.println("****** Crear Playlist ******");
        String name;

        if(CustomerController.isAuthenticatedCustomerPremium()){
            System.out.println("Ingrese el nombre de la playlist:");
            name = data.nextLine();
        }else{
            name = defaultPlaylistName;
        }
        
        PlaylistController.createPlaylist(name);
    }
    
    private void deletePlaylist() {
        System.out.println("****** Eliminar Playlist ******");
        String name;
        if(CustomerController.isAuthenticatedCustomerPremium()){
            if(!showPlaylists())
                return;
            System.out.println("Ingrese el nombre de la playlist:");
            name = data.nextLine();
        }else{
            name = defaultPlaylistName;
        }

        PlaylistController.removePlaylist(name);
    }

    private void addContentToPlaylist() 
    {
        System.out.println("****** Agregar multimedia a Playlist ******");
        String playlistName;
        if(CustomerController.isAuthenticatedCustomerPremium()){
            if(!showPlaylists())
                return;
            System.out.println("Ingrese el nombre de la playlist:");
            playlistName = data.nextLine();
        }else{
            playlistName = defaultPlaylistName;
        }

        Set<Content> contents = ContentController.getContents();

        if(contents.isEmpty()){
            System.out.println("No existen multimedias para agregar, registre alguna antes de proceder. Volviendo al menu principal...");
            return;
        }
            
        for (Content content : contents) {
            System.out.println(content.toString());
        }
        String contentName;
        System.out.println("Ingrese nombre de la multimedia:");
        contentName = data.nextLine();

        PlaylistController.addContentToPlaylist(playlistName, contentName);
    }


    private void removeContentFromPlaylist() {
        System.out.println("****** Eliminar Multimedia de Playlist ******");
        String name;
        
        if(CustomerController.isAuthenticatedCustomerPremium()){
            if(!showPlaylists())
                return;
            System.out.println("Ingrese el nombre de la playlist:");
            name = data.nextLine();
        }else{
            name = defaultPlaylistName;
        }
        
        Set<Content> contents = PlaylistController.getContentInPlaylist(name);;
        
        if (contents.isEmpty()) {
            System.out.println("No hay multimedias en la playlist.");
            return;
        }

        System.out.println("Multimedias en la playlist " + name + ":");
        for (Content content : contents) {
            System.out.println(content.toString());
        }
        String contentName;
        System.out.println("Ingrese el nombre de la multimedia a eliminar: ");
        contentName = data.nextLine();

        PlaylistController.removeContentFromPlaylist(name, contentName);
    }
    
    private void showContentInPlaylist() {
        System.out.println("****** Mostrar multimedias de una Playlist ******");
        String name;
        
        if(CustomerController.isAuthenticatedCustomerPremium()){
            if(!showPlaylists())
                return;
            System.out.println("Ingrese el nombre de la playlist:");
            name = data.nextLine();
        }else{
            name = defaultPlaylistName;
        }
        
        Set<Content> contents = PlaylistController.getContentInPlaylist(name);;
        
        if (contents.isEmpty()) {
            System.out.println("No hay multimedias en la playlist.");
            return;
        }

        System.out.println("Multimedias en la playlist " + name + ":");
        for (Content content : contents) {
            System.out.println(content.toString());
        }
    }

    private void playPlaylist()
    {
        System.out.println("****** Reproducir una Playlist ******");
        String name;
        
        if(CustomerController.isAuthenticatedCustomerPremium()){
            if(!showPlaylists())
                return;
            System.out.println("Ingrese el nombre de la playlist:");
            name = data.nextLine();
        }else{
            name = defaultPlaylistName;
        }
        System.out.println(PlaylistController.playPlaylist(name));
    }

    private boolean showPlaylists() {
        Set<Playlist> playlists = PlaylistController.getPlaylists();
        if (playlists.isEmpty()) {
            System.out.println("No tienes playlists.");
            return false;
        } else {
            System.out.println("Tus Playlists:");
            for (Playlist playlist : playlists) {
                System.out.println(playlist.toString());
            }
        }
        return true;
    }

    private void renamePlaylist(){
        System.out.println("****** Renombrar Playlist ******");
        String name, newName;

        System.out.println("Ingrese el nombre de la playlist a renombrar:");
        name = data.nextLine();

        System.out.println("Ingrese el nuevo nombre:");
        newName = data.nextLine();

        PlaylistController.renamePlaylist(name, newName);
    }
}
