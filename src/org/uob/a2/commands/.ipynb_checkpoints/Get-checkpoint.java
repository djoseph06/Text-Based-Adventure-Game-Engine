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

  this.commandType = CommandType.GET;

       this.value = item;
   }

       
  public String execute(GameState gameState) {

      Player player = gameState.getPlayer(); 
         
     Room currentRoom = gameState.getMap().getCurrentRoom();

        if(gameState.getPlayer().hasEquipment(this.value)) {
    Equipment pickedEquipment = gameState.getPlayer().getEquipment(this.value);
            player.addEquipment(pickedEquipment); 
              
              currentRoom.removeEquipment(pickedEquipment); 

              return this.value + "Pick up this equipment"; 
        }

      if(player.hasItem(this.value)) {

      Item pickedItem = player.getItem(this.value);
       
      player.addItem(pickedItem); 
       
      currentRoom.removeItem(pickedItem); 
       
       return this.value + "pick this Item"; 
      }

   
            return "No item to pick";
      
      }
  
  

    public String toString() {

        return "GET" + this.value; 
    }
}
  
