package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the look command, allowing the player to examine various elements of the game world.
 * 
 * <p>
 * The look command can provide details about the current room, its exits, features, or specific items and equipment.
 * Hidden objects are not included in the output unless explicitly revealed.
 * </p>
 */
public class Look extends Command {

private String target; 

   public Look(String target) {

       this.target = target;
       this.commandType = CommandType.LOOK; 
}

    public String execute(GameState gameState) {

   Room currentRoom = gameState.getMap().getCurrentRoom(); 
   String target = (this.value == null || this.value.isEmpty()) ? "room" : this.value;
 
   switch (this.target.toLowerCase()) {

    case "room":
        
             String description = "You are in the " + currentRoom.getName() + "\n" + currentRoom.getDescription() + "\n";

             if (!currentRoom.getItems().isEmpty()) {
                description += "Items in this room:\n";

                for(Item item : currentRoom.getItems()) {

                    description += item.getName() + ":" + item.getDescription() + "\n";
                }
            }   

             if(!currentRoom.getFeatures().isEmpty()) {
              description += "Features in this room:\n";

          for(Feature feature : currentRoom.getFeatures()) {
             description += feature.getName() + ":" + feature.getDescription() + "\n"; 
}
             
         return description.isEmpty() ? "There is nothing visible in the room" : description;      
}

    case "features": 
           String featuresDescription = "";

            if (currentRoom.getFeatures().isEmpty()) {
                featuresDescription = "There are no features visible in this room"; 
                    
                } else {
               
       featuresDescription = "Features in this room:\n";
         for(Feature feature : currentRoom.getFeatures()) {
            featuresDescription += feature.getName() + ": " + feature.getDescription() + "\n";
         }
                return featuresDescription; 
            }
        case "exits": 
            String exitsDescription = ""; 
         
            if (currentRoom.getExits().isEmpty()) {
                exitsDescription = "No exits in this room"; 

    } else {

       exitsDescription = "Exits in this room:\n";
       for(Exit direction : currentRoom.getExits()) {
            exitsDescription += direction + "\n";
                }
    
                
        return exitsDescription;
        }

    
    default:
 
Item item = currentRoom.getItemByName(this.value); 
            if(item != null) {
                return "Item: " + item.getName() + "\n" + item.getDescription(); 
            }
            
Feature feature = currentRoom.getFeatureByName(this.value);
            if(feature != null) {
                return "Feature: " + feature.getName() + "\n" + feature.getDescription();
            }
Equipment equipment = currentRoom.getEquipmentByName(this.value); 
            if(equipment != null) {
                return "Equipment: " +equipment.getName() + "\n" + equipment.getDescription(); 
            }

            return "There is nothing called here called " + this.value; 
    }
    
}
        
public String toString() {

return "LOOK" + this.value; 
}
    }






            