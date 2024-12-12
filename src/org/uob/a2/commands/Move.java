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
    Room currentRoom = gameState.getMap().getCurrentRoom();
     
   System.out.println("You are currently in: " + currentRoom.getName());

        // Find the exit in the specified direction
        Exit exit = currentRoom.getExitByDirection(direction);
        if (exit == null || exit.getHidden()) {
            return "No exit found in that direction.";
        }

        // Update the current room to the next room
        Room nextRoom = gameState.getMap().getRoom(exit.getNextRoom());
        if (nextRoom == null) {
            return "The next room is inaccessible.";
        }

        gameState.getMap().setCurrentRoom(nextRoom.getId());
        
    return "You move " + direction + " and arrive at: " + nextRoom.getName() + "\n" + nextRoom.getDescription();
    
}


@Override
    public String toString() {

        return "MOVE " + this.value; 
    }

}

            