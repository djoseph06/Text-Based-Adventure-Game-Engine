package org.uob.a2.utils;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;


import org.uob.a2.gameobjects.*;

/**
 * Utility class for parsing a game state from a file.
 * 
 * <p>
 * This class reads a structured text file to create a {@code GameState} object,
 * including the player, map, rooms, items, equipment, features, and exits.
 * </p>
 */
public class GameStateFileParser { 

   
 public static GameState parse(String filename) {
        Map gameMap = new Map();
        Player player = null;
        String currentRoomId = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            Room currentroom = null; 

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                // Skip empty or comment lines
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split(":", 2);
                if (parts.length < 2) continue;

                String key = parts[0].trim().toLowerCase();
                String value = parts[1].trim();

                switch (key) {
                    case "player":
                        player = new Player(value);  // Create a player from the player line
                        break;

                    case "map":
                        currentRoomId = value;  // Set the initial room
                        break;

         case "room":
         String[] roomData = value.split(",", 4);
         Room room = new Room(roomData[0].trim(), roomData[1].trim(), roomData[2].trim(),  Boolean.parseBoolean(roomData[3].trim()));
          gameMap.addRoom(room);
        if (currentRoomId != null && currentRoomId.equals(roomData[0].trim())) {
    gameMap.setCurrentRoom(currentRoomId);  // Set the current room
                        }
                        break;

    case "item":
    String[] itemData = value.split(",", 4);
    Item item = new Item(itemData[0].trim(), itemData[1].trim(), itemData[2].trim(), Boolean.parseBoolean(itemData[3].trim()));
    Room currentRoom = gameMap.getCurrentRoom();
if (currentRoom != null) {
                            currentRoom.addItem(item);  // Add item to the current room
                        }
                        break;

    case "equipment":
    String[] equipData = value.split(",", 8);
   Equipment equipment = new Equipment(equipData[0].trim(), equipData[1].trim(), equipData[2].trim(), Boolean.parseBoolean(equipData[3].trim()), 
new UseInformation(false, equipData[4].trim(), equipData[5].trim(), equipData[6].trim(), equipData[7].trim()));
    currentRoom = gameMap.getCurrentRoom();if (currentRoom != null) {
                            currentRoom.addEquipment(equipment);  // Add equipment to the current room
                        }
                        
                        break;
   
    case "container":
    case "feature":
    String[] featureData = value.split(",", 4);
    Feature feature = new Feature(featureData[0].trim(), featureData[1].trim(),     featureData[2].trim(),Boolean.parseBoolean(featureData[3].trim()));
currentRoom = gameMap.getCurrentRoom();
    if (currentRoom != null) {
                            currentRoom.addFeature(feature);  // Add feature (container) to the current room
                        }
                        break;

 case "exit":    
                        
String[] exitData = value.split(",", 5);

    if (exitData.length != 5) {
        throw new IllegalArgumentException("Invalid exit definition: " + value);
    }

    String id = exitData[0].trim();           // Exit ID
    String direction = exitData[1].trim();    // Direction (e.g., north, south, east)
    String description = exitData[2].trim();  // Exit description
    String nextRoom = exitData[3].trim();     // Next room ID
    boolean hidden = Boolean.parseBoolean(exitData[4].trim()); // Hidden status

    // Create and add the exit
    Exit exit = new Exit(id, direction, description, nextRoom, hidden);
    currentRoom = gameMap.getCurrentRoom();
    
    if (currentRoom != null) {
        currentRoom.addExit(exit);  // Add the exit to the current room
    } else {
        
         System.err.println("Error: Attempted to add exit to a null room.");
    }
    break;

        default:
                        
                break;
                }
            }

        } catch (IOException e) {
             throw new RuntimeException("Error reading game state file: " + filename, e);
        }

        // Ensure the current room is set
        if (currentRoomId != null && gameMap.getCurrentRoom() == null) {
            gameMap.setCurrentRoom(currentRoomId);  // Set the current room if not set yet
        }

        // Check if the player is properly set
        if (player == null) {
            throw new IllegalArgumentException("Player definition is missing from the game state file.");
        }

        // Return the new GameState with the populated map and player
        return new GameState(gameMap, player);
    }
}
   

