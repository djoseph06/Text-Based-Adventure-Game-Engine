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
        Room currentRoom = gameState.getMap().getCurrentRoom(); 

        String statusMessage = "Player status update:\n "; 
            statusMessage += "Current Room: " + currentRoom.getName(); 
            statusMessage += "Room description: " + currentRoom.getDescription(); 

        if(!player.getInventory().isEmpty()) {
            statusMessage += "Inventory:\n";

        for(Item item : player.getInventory()) {

            statusMessage += " " + item.getName() + item.getDescription() + "\n";
    }
        } else {
        statusMessage += "Inventory: Empty";

            }
    
    return statusMessage; 

    }

    @Override
    public String toString() {
    
   return "STATUS" + this.value; 
    }
}



            

        