package org.uob.a2.gameobjects;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.*;
import java.nio.file.*;

import org.uob.a2.utils.*;

/**
 * Represents the game map, which consists of a collection of rooms and the current room the player is in.
 * 
 * <p>
 * The map allows for navigation between rooms, adding new rooms, and managing the current room context.
 * </p>
 */

public class Map { 

    private Room currentRoom;

    private ArrayList <Room> rooms;

    private HashMap <String, Room> map;

    public Map() {

    this.map = new HashMap<>();
    this.rooms = new ArrayList<>(); 
    }

    public Room getCurrentRoom() { 

    return this.currentRoom;  
    
    }

    public Room getRoom(String roomId) {
    for (Room room : rooms) {
        if (room.getId().equals(roomId)) {
            return room;
        }
    }
    return null;
}


public void addRoom(Room room) {
    rooms.add(room);
    this.map.put(room.getId(), room); 
}
    
public void setCurrentRoom(String roomId) {
    Room room = getRoom(roomId);
    if (room != null) {
        this.currentRoom = room;
    } else {
        System.err.println("Error: Room with ID '" + roomId + "' does not exist.");
    }
}

    
 public ArrayList<Room> getRooms() {
        return this.rooms; 
    }
        
public String displayMap() {
        // int gridSize = 6;
        // char[][] grid = new char[gridSize][gridSize];

        // // Fill the grid with spaces
        // for (int i = 0; i < gridSize; i++) {
        //     for (int j = 0; j < gridSize; j++) {
        //         grid[i][j] = ' ';
        //     }
        // }

        // // Populate the grid with rooms
        // for (Room room : rooms) {
        //     int x = room.getX(); // Assuming Room has coordinates x and y
        //     int y = room.getY();
        //     if (room.getId().equals(currentRoomId)) {
        //         grid[y][x] = 'X'; // Current room
        //     } else if (!room.isHidden()) {
        //         grid[y][x] = '.'; // Discovered room
        //     }
        // }

        // // Build the map as a string
        // StringBuilder mapDisplay = new StringBuilder("Display of the Map:\n");
        // for (int i = 0; i < gridSize; i++) {
        //     for (int j = 0; j < gridSize; j++) {
        //         mapDisplay.append(grid[i][j]);
        //     }
        //     mapDisplay.append("\n");
        // }

        // return mapDisplay.toString();
    return null;
    }

             
     

 

            
    /**
     * Returns a string representation of the map, including all rooms.
     *
     * @return a string describing the map and its rooms
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Map:\n");
        for (Room r : this.rooms) {
            out.append(r.toString()).append("\n");
        }
        return out.toString();
    }
}

