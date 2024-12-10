package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the quit command, allowing the player to exit the game.
 * 
 * <p>
 * The quit command signals the end of the game session and provides a summary of the player's
 * current status before termination.
 * </p>
 */
public class Quit extends Command {

    public Quit() { 

       this.commandType = CommandType.valueOf("QUIT"); // Directly assigning commandType here
       this.value = "";

    }

    public String execute(GameState gameState) {

        Player player = gameState.getPlayer();
        String result = "Game over: Thanks for playing!\n";

        // Check if the player has any items in the inventory
        if (!player.getInventory().isEmpty()) {
            result += "Your inventory:\n";
            for (Item item : player.getInventory()) {
                result += " > " + item.getName() + ": " + item.getDescription() + "\n";
            }
        } else {
            result += "You have no items in your inventory.\n";
        }

        // Return the result which includes the game-over message and the inventory status
        return result;
    }
                
    

 public String toString() {

 return "QUIT"; 
            }
} 
        