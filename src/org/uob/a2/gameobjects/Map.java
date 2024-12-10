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
    
 
 this.currentRoom = map.get(roomId); 
}
        
public void displayMap() {

    System.out.println("Map display");
     for (Room room : rooms) {
        System.out.println("Room ID: " + room.getId());
        System.out.println("Room Name: " + room.getName());
        System.out.println("Room Description: " + room.getDescription()); 
        System.out.println();    
     }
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

