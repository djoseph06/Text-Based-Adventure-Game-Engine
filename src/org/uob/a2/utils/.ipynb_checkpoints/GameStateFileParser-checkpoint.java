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
            Room currentRoom = null;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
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
                        currentRoomId = value;
                        break;

                    case "room":
                        String[] roomData = value.split(",", 4);
                        currentRoom = new Room(roomData[0].trim(), roomData[1].trim(), roomData[2].trim(),
                                Boolean.parseBoolean(roomData[3].trim()));
                        gameMap.addRoom(currentRoom);
                        if (currentRoomId != null && currentRoomId.equals(roomData[0].trim())) {
                            gameMap.setCurrentRoom(currentRoomId);
                        }
                        break;

                    case "item":
                        String[] itemData = value.split(",", 4);
                        Item item = new Item(itemData[0].trim(), itemData[1].trim(), itemData[2].trim(),
                                Boolean.parseBoolean(itemData[3].trim()));
                        if (currentRoom != null) currentRoom.addItem(item);
                        break;

                    case "equipment":
                        String[] equipData = value.split(",", 8);
                        Equipment equipment = new Equipment(
                                equipData[0].trim(), equipData[1].trim(), equipData[2].trim(),
                                Boolean.parseBoolean(equipData[3].trim()),
                                new UseInformation(false, equipData[4].trim(), equipData[5].trim(),
                                        equipData[6].trim(), equipData[7].trim()));
                        if (currentRoom != null) currentRoom.addEquipment(equipment);
                        break;

                    case "feature":
                        String[] featureData = value.split(",", 4);
                        Feature feature = new Feature(featureData[0].trim(), featureData[1].trim(),
                                featureData[2].trim(), Boolean.parseBoolean(featureData[3].trim()));
                        if (currentRoom != null) currentRoom.addFeature(feature);
                        break;

                    case "exit":
                        String[] exitData = value.split(",", 5);
                        Exit exit = new Exit(exitData[0].trim(), exitData[1].trim(), exitData[2].trim(),
                                exitData[3].trim(), Boolean.parseBoolean(exitData[4].trim()));
                        if (currentRoom != null) currentRoom.addExit(exit);
                        break;

                    default:
                        break; 
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error reading game state file: " + filename, e);
        }

        if (player == null) throw new IllegalArgumentException("Player definition is missing.");
        if (gameMap.getCurrentRoom() == null) throw new IllegalArgumentException("No current room set.");

        return new GameState(gameMap, player);
    }
}

