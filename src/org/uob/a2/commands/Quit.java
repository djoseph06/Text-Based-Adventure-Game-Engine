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

       this.commandType = CommandType.QUIT; // Directly assigning commandType here
       this.value = "";

    }

    public String execute(GameState gameState) {
         System.out.println("GAME OVER - Thanks for playing"); 

        String inventory = gameState.getPlayer().getInventory().isEmpty() ? "No items in inventory" : "Inventory: " + gameState.getPlayer().getInventory(); 

        String equipment = gameState.getPlayer().getEquipment().isEmpty() ? "You don't have any equipments" : "Equipment: " + gameState.getPlayer().getEquipment(); 

        return equipment + "\n" + inventory; 

                }
    

                public String toString() {

                return "QUIT"; 
            }
        }
        