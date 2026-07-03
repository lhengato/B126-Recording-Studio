/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.controller.SongController;
import com.joysistvi.recordingapp.repository.SongRepo;
import com.joysistvi.recordingapp.repository.SongRepoImpl;
import com.joysistvi.recordingapp.service.SongService;


public class Dashboard {
    
    public static void main(String[] args) {
        
//        System.out.println("=== RecordingApp Main Dashboard====");
//        System.out.println("1. Song Dashboard");
//        System.out.println("2. Album Dashboard");
//        System.out.println("3. User Dashboard");
//        System.out.println("Choose an option...");
        DbConnection db = new DbConnection ();
        SongRepo songRepo = new SongRepoImpl(db);
        SongService songService = new SongService(songRepo);
        SongController songController = new SongController(songService);
        SongView songView = new SongView (songController);
        songView.dashBoard();
        
        System.out.println("=== RecordingApp Main Dashboard====");
        System.out.println("1. Song Dashboard");
        System.out.println("2. Album Dashboard");
        System.out.println("3. User Dashboard");
        System.out.println("Choose an option...");
        
                
    }
    
}
