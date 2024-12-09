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
    this.value = target;
    commandType = CommandType.USE;
}

public String execute(GameState gameState) {
     Player player = gameState.getPlayer(); 
    
    if(!player.hasEquipment(this.value)) {
        
        System.out.println("You don't have the equipment " + this.value);
    }

    Equipment equipment = player.getEquipment(this.value); 
    
    Room currentRoom = gameState.getCurrentRoom(); 

    GameObject targetObject = gameState.getMap().getCurrentRoom().getFeatureByName(target);
    if(targetObject == null) {
        return "The target " + target + "is not in this room."; 
    }

    String result = equipment.use(targetObject, gameState); 
    return (result != null) ? result : "You used the " + equipmentName + "on " + target; 
}
    
    @Override 
    public String toString() {
        
        return "USE " + this.value + " on " + target;
    }
}

        