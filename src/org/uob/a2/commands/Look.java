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

       this.value = target;
       this.commandType = CommandType.valueOf("LOOK"); 
}

   @Override
    public String execute(GameState gameState) {
        Room currentRoom = gameState.getMap().getCurrentRoom();

        // Handle "look room"
        if (this.value == null || this.value.isEmpty() || this.value.equalsIgnoreCase("room")) {
            StringBuilder roomDescription = new StringBuilder();
            roomDescription.append(currentRoom.getDescription()).append("\n");

            // Show visible items
            for (Item item : currentRoom.getItems()) {
                if (!item.getHidden()) {
                    roomDescription.append(item.getName()).append(": ").append(item.getDescription()).append("\n");
                }
            }

            // Show visible equipment
            for (Equipment equipment : currentRoom.getEquipments()) {
                if (!equipment.getHidden()) {
                    roomDescription.append(equipment.getName()).append(": ").append(equipment.getDescription()).append("\n");
                }
            }

            return roomDescription.toString().trim();
        }

        // Handle "look exits"
        if (this.value.equalsIgnoreCase("exits")) {
            StringBuilder exitsDescription = new StringBuilder("The available exits are:\n");
            for (Exit exit : currentRoom.getExits()) {
                if (!exit.getHidden()) {
                    exitsDescription.append("- ").append(exit.getDescription()).append("\n");
                }
            }
            return exitsDescription.toString().trim();
        }

        // Handle "look features"
        if (this.value.equalsIgnoreCase("features")) {
            StringBuilder featuresDescription = new StringBuilder("You also see:\n");
            for (Feature feature : currentRoom.getFeatures()) {
                if (!feature.getHidden()) {
                    featuresDescription.append("- ").append(feature.getName()).append(": ").append(feature.getDescription()).append("\n");
                }
            }
            return featuresDescription.toString().trim();
        }

        // Handle looking at a specific item
        Item item = currentRoom.getItemByName(this.value);
        if (item != null && !item.getHidden()) {
            return item.getDescription();
        }

        // Handle looking at a specific feature
        Feature feature = currentRoom.getFeatureByName(this.value);
        if (feature != null && !feature.getHidden()) {
            return feature.getDescription();
        }

        // Handle looking at hidden objects
        return "";
    }

    

    @Override
    public String toString() {
        return "LOOK " + (this.value != null ? this.value : "room");
    }
}






            