/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.Song;
import java.util.List;


public interface SongRepo {
    
    public List<Song> getAllSongs();
    public abstract boolean createSong(Song song);
    public boolean updateSongTitle(int id, String newTitle);

    
}
