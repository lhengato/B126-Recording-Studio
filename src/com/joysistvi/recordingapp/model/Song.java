/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.model;



// Encapsulated Class
public class Song {
    
    
   // private fields
    int id;
    String title;
    String length;
    String genre;
    int album_id;
    int is_archived;

    public Song() {
    }

    public Song(int id, String title, String length, String genre, int album_id, int is_archived) {
        this.id = id;
        this.title = title;
        this.length = length;
        this.genre = genre;
        this.album_id = album_id;
        this.is_archived = is_archived;
    }
    
    

    public Song(int id, String title, String length, String genre, int album_id) {
        this.title = title;
        this.length = length;
        this.genre = genre;
        this.album_id = album_id;
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getAlbum_id() {
        return album_id;
    }

    public void setAlbum_id(int album_id) {
        this.album_id = album_id;
    }

    public int getIs_archived() {
        return is_archived;
    }

    public void setIs_archived(int is_archived) {
        this.is_archived = is_archived;
    }
    
    
    
    
}
