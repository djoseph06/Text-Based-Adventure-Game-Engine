package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the move command, allowing the player to navigate to a different room in the game world.
 * 
 * <p>
 * The move command checks if the specified direction corresponds to an available exit in the current room.
 * If a matching exit is found, the player's location is updated to the connected room.
 * </p>
 */
public class Move extends Command {

private final String direction; 

  
public Move(String direction) {
 
this.value = direction; 
this.direction = direction;
this.commandType = CommandType.valueOf("MOVE");
}
    
public String execute(GameState gameState) {

    // Checking if player typed value = the id of an exit
    for (Exit correctExit : gameState.getMap().getCurrentRoom().getExits()) {
        if (correctExit.getName().equalsIgnoreCase(this.value) && !correctExit.getHidden()) {
            gameState.getMap().setCurrentRoom(correctExit.getNextRoom());
            return "Moving towards " + this.value + "\n";
        }
    }

    return "No exit found in that direction.";
}

public String toString() {
    return "MOVE: " + this.value;
}
}
            