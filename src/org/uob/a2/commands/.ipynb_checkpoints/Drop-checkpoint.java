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

private String item; 


    public Drop(String item ) { 

        this.value = item;
        this.commandType = commandType.DROP;

    }

        
        
    public String execute(GameState gameState) { 

     Player player = gameState.getPlayer(); 
         
     Room currentRoom = gameState.getMap().getCurrentRoom();

  if(player.hasItem(this.value)) {
      
      Item droppedItem = player.getItem(this.value);
      
      player.removeItem(droppedItem); 
      
      currentRoom.addItem(droppedItem);

          return this.value + "Item has been removed and dropped in the room \n You don't have the item: " + this.value;
  
  }

 
     
  if(gameState.getPlayer().hasEquipment(this.value)) {

          
              Equipment droppedEquipment = gameState.getPlayer().getEquipment(this.value);
              
              player.removeEquipment(droppedEquipment); 
              
              currentRoom.addEquipment(droppedEquipment); 

              return value + "Equipment removed";
  }
   return  "No such equipment exists";
}
 

    public String toString() {
          return "DROP" + this.value; 
      }
      
}     
