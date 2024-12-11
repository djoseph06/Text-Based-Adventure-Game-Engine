package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the drop command, allowing the player to drop an item from their inventory into the current room.
 * 
 * <p>
 * This command checks if the player possesses the specified item and, if so, removes it from their inventory
 * and adds it to the current room. If the player does not have the item, an error message is returned.
 * </p>
 */
public class Drop extends Command {

 

   
    public Drop(String item ) { 

        this.value = item;
        this.commandType = CommandType.valueOf("DROP"); 

    }
        @Override
        public String execute(GameState gameState) {
        Player player = gameState.getPlayer();
        Room currentRoom = gameState.getMap().getCurrentRoom();


        System.out.println("Attempting to drop item: " + this.value);

        // Check if the player has the item to drop
        if (player.hasItem(this.value)) {
            Item droppedItem = player.getItem(this.value); // Get the item using this.value
            player.removeItem(droppedItem); // Remove the item from the player
            currentRoom.addItem(droppedItem); // Add item to the room
            return "You drop: " + this.value; // Success message
        }

        // If not an item, check if it's equipment
        if (player.hasEquipment(this.value)) {
            Equipment droppedEquipment = player.getEquipment(this.value); // Get the equipment using this.value
            player.removeEquipment(droppedEquipment); // Remove the equipment from the player
            currentRoom.addEquipment(droppedEquipment); // Add equipment to the room
            return "You drop: " + this.value; // Success message
        }
        
            
        // If the item is neither in the player's inventory nor equipment
        return "You cannot drop: " + this.value; // Error message
    }

 
    @Override 
    public String toString() {
          return "DROP" + this.value; 
      }
      
}     
