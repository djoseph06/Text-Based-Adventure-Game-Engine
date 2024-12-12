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
        this.commandType = CommandType.valueOf("USE");
    }

    @Override
    public String execute(GameState gameState) {
        Player player = gameState.getPlayer();
        Room currentRoom = gameState.getMap().getCurrentRoom();

        // Check if the player has the specified equipment
        if (!player.hasEquipment(equipmentName)) {
            return "You do not have " + equipmentName + ".";
        }

        Equipment equipment = player.getEquipment(equipmentName);

        // Check if the equipment has already been used
        if (equipment.getUseInformation().isUsed()) {
            return "You have already used " + equipmentName + ".";
        }

        // Validate the target feature in the current room
        Feature targetFeature = currentRoom.getFeatureByName(target);
        if (targetFeature == null) {
            return "Invalid target: " + target + ".";
        }

        // Check if the target is a container (if required)
        if (!(targetFeature instanceof Container)) {
            return "You cannot use " + equipmentName + " on " + target + ".";
        }

        Container container = (Container) targetFeature;

        // Validate UseInformation to match the container ID
        UseInformation useInfo = equipment.getUseInformation();
        if (!useInfo.getTarget().equals(container.getId())) {
            return "You cannot use " + equipmentName + " on " + target + ".";
        }

        // Successfully use the equipment
        container.setHidden(false);
        useInfo.setUsed(true);
        return useInfo.getMessage();
    }

    @Override
    public String toString() {
        return "USE " + equipmentName + " on " + target;
    }
}

    


    


        