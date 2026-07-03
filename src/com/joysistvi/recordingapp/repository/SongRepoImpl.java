/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;
import com.joysistvi.recordingapp.model.Song;
import java.sql.PreparedStatement;

public class SongRepoImpl implements SongRepo {
    
      // dependency Injection - Constructor Injection
    
    private final DbConnection dbConnection;
    
    public SongRepoImpl (DbConnection dbConnection) {
       this.dbConnection = dbConnection;
    }



    @Override
    public List<Song> getAllSongs() {
        List<Song> songs = new ArrayList <>();
        String query = "SELECT * FROM songs WHERE is_archieved = 0";
        
        //try-catch with resources
        try (Connection conn = dbConnection.connect();
                Statement stmnt = conn.createStatement();
                ResultSet res = stmnt.executeQuery (query);)  {
            
           
            while (res.next ()) {
                songs.add(new Song(
            res.getInt("id"),
            res.getString("title"),
            res.getString("length"),
            res.getString("genre"),
            res.getInt("album_id")
            ));
               
                           
            }
            
        
        } catch (Exception e) {
            System.out.println("Read Songs: " + e.getMessage());
            
        }
    
        return songs;
    }
    

    @Override
    public boolean createSong(Song song) {
        String query = "INSERT INTO songs (title, length, genre, album_id) "
                 + "VALUES (?, ?, ?, ?)";

    try (Connection conn = dbConnection.connect();
         PreparedStatement prep = conn.prepareStatement(query)) {

        prep.setString(1, song.getTitle());
        prep.setString(2, song.getLength());
        prep.setString(3, song.getGenre());
        prep.setInt(4, song.getId());

        int rows = prep.executeUpdate();
        return rows > 0;

    } catch (Exception e) {
        System.out.println("Create Song: " + e.getMessage());
        return false;
    }
        
 }
    public boolean updateSongTitle(int id, String newTitle) {

    String query = "UPDATE songs SET title = ? WHERE id = ?";

    try (Connection conn = dbConnection.connect();
         PreparedStatement prep = conn.prepareStatement(query)) {

        prep.setString(1, newTitle);
        prep.setInt(2, id);

        return prep.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println("Update Song: " + e.getMessage());
        return false;
    }
}

  
    
}
