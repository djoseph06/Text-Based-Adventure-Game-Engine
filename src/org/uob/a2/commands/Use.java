package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the use command, allowing the player to use equipment on a specific target in the game.
 * 
 * <p>
 * The use command checks if the player has the specified equipment and whether it can interact with
 * the target. The target can be a feature, item, or the current room, depending on the game context.
 * </p>
 */
public class Use extends Command {

    private String equipmentName; 
    private String target; 

  public Use(String equipmentName, String target) {

    this.equipmentName = equipmentName; 
    this.target = target;
    commandType = CommandType.valueOf("USE");
}

public String execute(GameState gameState) {
     
    Player player = gameState.getPlayer(); 

    Room currentRoom = gameState.getMap().getCurrentRoom();

    
    
        // Check if the player has the specified equipment
        if (!player.hasEquipment(equipmentName)) {
            return "You do not have " + equipmentName;
        }

        Equipment equipment = player.getEquipment(equipmentName);
            System.out.println("val: " + equipmentName);
    System.out.println("player" + player);
            System.out.println("equipment: " + equipment);
            System.out.println("use" + equipment.getUseInformation().isUsed());
    

        // Check if the equipment has already been used
        if (equipment.getUseInformation().isUsed()) {
            return "You have already used " + equipmentName;
        }

        // Find the target feature in the current room
        Feature targetFeature = currentRoom.getFeatureByName(target);
        if (targetFeature == null || !(targetFeature instanceof Container)) {
            return "Invalid use target: " + target;
        }

        // Use the equipment on the target
        Container container = (Container) targetFeature;
        UseInformation useInfo = equipment.getUseInformation();

        if (!useInfo.getTarget().equals(container.getId())) {
            return "Invalid use target: " + target;
        }

        container.setHidden(false); // Reveal the container
        useInfo.setUsed(true); // Mark the equipment as used

        return useInfo.getMessage();
    }

    /**
     * Returns a string representation of the use command.
     *
     * @return a string describing the use command
     */
    @Override
    public String toString() {
        return "USE " + this.value + " on " + target;
    }
}

    


    


        