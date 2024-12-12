package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the status command, allowing the player to retrieve information
 * about their inventory, specific items, or their overall status.
 * 
 * <p>
 * The status command can display a list of items in the player's inventory, 
 * provide details about a specific item, or show the player's general status.
 * </p>
 */
public class Status extends Command {

public Status(String topic) {

    this.value = topic; 

    commandType = CommandType.valueOf("STATUS"); 
  
}

    public String execute(GameState gameState) {

           Player player = gameState.getPlayer();

        // Default to "player" status if no topic is provided
        String topic = (this.value == null || this.value.isEmpty()) ? "player" : this.value.toLowerCase();

        switch (topic) {
            case "inventory":
                String inventoryStatus = "Inventory:\n";

                // Add items to the inventory status
                for (Item item : player.getInventory()) {
                    inventoryStatus += item.getName() + ": " + item.getDescription() + "\n";
                }

                // Add equipment to the inventory status
                for (Equipment equipment : player.getEquipment()) {
                    inventoryStatus += equipment.getName() + ": " + equipment.getDescription() + "\n";
                }

                // If inventory is empty
                if (inventoryStatus.equals("Inventory:\n")) {
                    inventoryStatus = "Inventory: Empty";
                }

                return inventoryStatus;

            case "player":
                // Return basic player information
                return "Player: " + player.getName();
            
            case "map":
                return displayMap(gameState);

            default:
                // Check for specific items
                Item item = player.getItem(this.value);
                if (item != null) {
                    return item.getDescription();
                }

                // Check for specific equipment
                Equipment equipment = player.getEquipment(this.value);
                if (equipment != null) {
                    return equipment.getDescription();
                }

                // Invalid topic, return an empty string
                return "";
        }
    }

        
    public String displayMap(GameState gameState) {
        // Define a 5x5 grid map
        int rows = 5;
        int cols = 5;
        String[][] grid = new String[rows][cols];

        // Initialize grid with dots
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = ".";
            }
        }

        // Hardcode room positions
        grid[0][2] = "E";  // Entrance Hall
        grid[1][2] = "L";  // Living Room
        grid[2][2] = "D";  // Underground Dungeon
        grid[2][1] = "T";  // Treasure Room
        grid[2][3] = "L2"; // Lower Dungeon
        grid[3][1] = "DR"; // Dark Room
        grid[3][3] = "DL"; // Dragon's Lair
        grid[4][2] = "O";  // Outside

        // Mark the current room
        Room currentRoom = gameState.getMap().getCurrentRoom();
        String currentRoomId = currentRoom.getId();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c].equalsIgnoreCase(currentRoomId)) {
                    grid[r][c] = "*";  
                }
            }
        }

        // Build the map display string
        StringBuilder mapOutput = new StringBuilder(" Map:\n");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                mapOutput.append(grid[r][c]).append(" ");
            }
            mapOutput.append("\n");
        }

        return mapOutput.toString();
    }
    

    @Override
    public String toString() {
        return "STATUS " + (this.value != null ? this.value : "");
    }
}




            

        