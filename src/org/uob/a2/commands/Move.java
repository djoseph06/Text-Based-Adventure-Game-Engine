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

private String Direction; 

  
public Move(String direction) {
 this.value = direction;
this.commandType = CommandType.MOVE;

}

public String execute(GameState gameState) {

    Player player = gameState.getPlayer(); 
    Room currentRoom = gameState.getMap().getCurrentRoom(); 

    Room nextRoom = currentRoom.getNextRoom(this.value); 

    gameState.getMap().setCurrentRoom(nextRoom.getName()); 

    if(nextRoom != null) {

        return "You have moved to " + nextRoom.getName() + "There are" + nextRoom.getDescription(); 
    
    } else {

        return "You cannot move in this direction"; 
    }
}

@Override
    public String toString() {

        return "MOVE" + this.value; 
    }

}

            