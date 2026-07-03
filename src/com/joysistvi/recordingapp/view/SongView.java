/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.recordingapp.view;

//service needs song repo

import com.joysistvi.recordingapp.controller.SongController;
import com.joysistvi.recordingapp.model.Song;
import java.util.Scanner;
//import com.joysistvi.recordingapp.service.SongService;





public class SongView {
    
    private final SongController SongController;
    
    public SongView (SongController songController) {
        this.SongController = songController;
    } 
    
   public void dashBoard () {
       Scanner scanner = new Scanner (System.in);
       
       boolean running = true;
       
       while (running) {
           System.out.println("\n=== Song Dashboard====");
           System.out.println("1. Add Song");
           System.out.println("2. View All Songs");
           System.out.println("3. UpdateSong");
           System.out.println("4. Delete Song");
           System.out.println("5. Archive Song");
           System.out.println("6. Restore Song");
           System.out.println("Choose an options: ");
           
           int choice = scanner.nextInt();
           scanner.nextLine(); // consume newline
           
           switch (choice) {
               case 1:
                   break;
               case 2:
                    for (Song song : SongController.listSongs()) {
                    System.out.println(song.getId() + " - " + song.getTitle());
                    }
                    break;
               case 3:
                   System.out.println("Enter song title: ");
                   String title = scanner.nextLine();
                   //boolean created = songController.createSong (new Song(title));
                   //System.out.println(created ? "Song added sucessfully!" : "Final to add");
                   
           }
    
       }
       
   }
   
    public static void main(String[] args) {
//       dashboard();
   }
 
   
}

