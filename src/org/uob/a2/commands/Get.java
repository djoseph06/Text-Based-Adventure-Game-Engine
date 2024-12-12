package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the get command, allowing the player to pick up an item from the current room and add it to their inventory.
 * 
 * <p>
 * This command checks if the specified item is present in the current room. If the item exists and the player
 * does not already have it, the item is added to the player's inventory and removed from the room. Otherwise,
 * an appropriate message is returned.
 * </p>
 */
public class Get extends Command {

    private String item;
     
    

   public Get(String item) { 

  this.commandType = CommandType.valueOf("GET");

       this.value = item;
   }

       
  public String execute(GameState gameState) {

      Player player = gameState.getPlayer();
        Room currentRoom = gameState.getMap().getCurrentRoom();
        
        // Check if the player already has the item
        if (player.hasItem(this.value)) {
            return "You already have " + this.value;
        }

        // Check if the item exists in the room
        Item item = currentRoom.getItemByName(this.value);
        if (item != null) {
            player.addItem(item);
            currentRoom.removeItem(item);
            return "You pick up: " + this.value;
        }

        // Check if the equipment exists in the room
        Equipment equipment = currentRoom.getEquipmentByName(this.value);
        if (equipment != null) {
            player.addEquipment(equipment);
            currentRoom.removeEquipment(equipment);
            return "You pick up: " + this.value;
        }


        // If the item or equipment doesn't exist in the room
        return "No " + this.value + " to get.";


  }
  
  public String toString() {

        return "GET" + this.value; 
    }
}
  /**
 * Represents the get command, allowing the player to pick up an item or equipment from the current room 
 * and add it to their inventory or equipment list. Player gains points when items are picked up.
 */
