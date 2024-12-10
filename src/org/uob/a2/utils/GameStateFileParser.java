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

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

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
     player = new Player(value);
     break;

    case "map":
    gameMap.setCurrentRoom(value);
    break;

                    
   case "room":
   String[] roomData = value.split(",", 4);
   Room room = new Room(roomData[0].trim(), roomData[1].trim(), roomData[2].trim(), Boolean.parseBoolean(roomData[3].trim()));
   gameMap.addRoom(room);
   break;

  case "item":
  String[] itemData = value.split(",", 4);
  Item item = new Item(itemData[0].trim(), itemData[1].trim(), itemData[2].trim(), Boolean.parseBoolean(itemData[3].trim()));
  Room currentRoom = gameMap.getCurrentRoom();
  if (currentRoom != null) {
  currentRoom.addItem(item);
                        }
                        break;

 case "equipment":
 String[] equipData = value.split(",", 8);
 Equipment equipment = new Equipment(equipData[0].trim(), equipData[1].trim(), equipData[2].trim(), Boolean.parseBoolean(equipData[3].trim()), new UseInformation(false, equipData[4].trim(), equipData[5].trim(), equipData[6].trim(), equipData[6].trim()));
gameMap.getCurrentRoom().addEquipment(equipment);
break;

    case "container":
   String[] containerData = value.split(",", 4);
   Feature container = new Feature(containerData[0].trim(), containerData[1].trim(), containerData[2].trim(),      Boolean.parseBoolean(containerData[3].trim()));
gameMap.getCurrentRoom().addFeature(container);
        break;

    case "exit":
        String[] exitData = value.split(",", 6);
        Room sourceRoom = gameMap.getRoom(exitData[3].trim());
        Room destinationRoom = gameMap.getRoom(exitData[4].trim());
        if (sourceRoom != null && destinationRoom != null) {
        Exit exit = new Exit(exitData[0].trim(), exitData[1].trim(), exitData[2].trim(), destinationRoom.toString(), Boolean.parseBoolean(exitData[5].trim()));
 sourceRoom.addExit(exit);
                        }
        break;

                    default:
                        System.out.println("Unrecognized key: " + key);
                }
            }

 // if (player == null) throw new IllegalArgumentException("Player definition is missing from the game state file.");
if (gameMap.getCurrentRoom() == null) throw new IllegalArgumentException("Map definition is missing from the game state file.");

            return new GameState(gameMap, player);
        } catch(Exception e) {
            System.out.println(e.getClass());
        }
        return null;
        
    }
}
      

   

