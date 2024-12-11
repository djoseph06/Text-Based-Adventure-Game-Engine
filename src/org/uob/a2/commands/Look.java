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

public String execute(GameState gameState) {
        Room currentRoom = gameState.getMap().getCurrentRoom();

        // Default behavior is to "look" at the room if no target is provided
        String target = (this.value == null || this.value.isEmpty()) ? "room" : this.value;

        switch (target.toLowerCase()) {
            case "room":
                String roomDescription = "You are in the " + currentRoom.getName() + "\n" + currentRoom.getDescription() + "\n";

                // Show items in the room
                if (!currentRoom.getItems().isEmpty()) {
                    roomDescription += "Items in this room:\n";
                    for (Item item : currentRoom.getItems()) {
                        if (!item.getHidden()) {
                            roomDescription += item.getName() + ": " + item.getDescription() + "\n";
                        }
                    }
                }

                // Show features in the room
                if (!currentRoom.getFeatures().isEmpty()) {
                    roomDescription += "Features in this room:\n";
                    for (Feature feature : currentRoom.getFeatures()) {
                        if (!feature.getHidden()) {
                            roomDescription += feature.getName() + ": " + feature.getDescription() + "\n";
                        }
                    }
                }

                // Show exits in the room
                if (!currentRoom.getExits().isEmpty()) {
                    roomDescription += "Exits in this room:\n";
                    for (Exit exit : currentRoom.getExits()) {
                        if (!exit.getHidden()) {
                            roomDescription += exit.getName() + ": " + exit.getDescription() + "\n";
                        }
                    }
                }

                return roomDescription.trim();

            case "features":
                String featuresDescription = "";
                if (currentRoom.getFeatures().isEmpty()) {
                    featuresDescription = "There are no features visible in this room.";
                } else {
                    featuresDescription = "Features in this room:\n";
                    for (Feature feature : currentRoom.getFeatures()) {
                        if (!feature.getHidden()) {
                            featuresDescription += feature.getName() + ": " + feature.getDescription() + "\n";
                        }
                    }
                }
                return featuresDescription.trim();

            case "exits":
                String exitsDescription = "";
                if (currentRoom.getExits().isEmpty()) {
                    exitsDescription = "No exits in this room.";
                } else {
                    exitsDescription = "Exits in this room:\n";
                    for (Exit exit : currentRoom.getExits()) {
                        if (!exit.getHidden()) {
                            exitsDescription += exit.getName() + ": " + exit.getDescription() + "\n";
                        }
                    }
                }
                return exitsDescription.trim();

            default:
                // Look for a specific item
                Item item = currentRoom.getItemByName(this.value);
                if (item != null && !item.getHidden()) {
                    return "Item: " + item.getName() + "\n" + item.getDescription();
                }

                // Look for a specific feature
                Feature feature = currentRoom.getFeatureByName(this.value);
                if (feature != null && !feature.getHidden()) {
                    return "Feature: " + feature.getName() + "\n" + feature.getDescription();
                }

                // Look for specific equipment
                Equipment equipment = currentRoom.getEquipmentByName(this.value);
                if (equipment != null && !equipment.getHidden()) {
                    return "Equipment: " + equipment.getName() + "\n" + equipment.getDescription();
                }

                // If no match is found, return an empty string
                return "";
        }
    }

    @Override
    public String toString() {
        return "LOOK " + (this.value != null ? this.value : "");
    }
}






            