/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.repository.SongRepo;
import java.util.List;

public class SongService {

    private final SongRepo songRepo;

    public SongService(SongRepo songRepo) {
        this.songRepo = songRepo;
    }

    // Create song with validation
    public boolean createSong(Song song) {
        if (song.getTitle() == null || song.getTitle().isEmpty()) {
            System.out.println("Song title cannot be empty.");
            return false;
        }

        return songRepo.createSong(song);
    }

    // List all songs
    public List<Song> listSongs() {
        return songRepo.getAllSongs();
    }

    // Update song title
    public boolean updateSongTitle(int id, String newTitle) {
        if (newTitle == null || newTitle.isEmpty()) {
            System.out.println("Song title cannot be empty.");
            return false;
        }

        return songRepo.updateSongTitle(id, newTitle);
    }
}