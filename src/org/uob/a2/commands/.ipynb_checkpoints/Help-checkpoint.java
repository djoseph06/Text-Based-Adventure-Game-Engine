package org.uob.a2.commands;

import org.uob.a2.gameobjects.*;

/**
 * Represents the help command, providing the player with instructions or information
 * about various topics related to the game.
 * 
 * <p>
 * The help command displays information on how to play the game, including details about 
 * available commands, their syntax, and their purpose.
 * </p>
 */
public class Help extends Command {

  private String value; 


    public Help(String topic) {

   this.value = topic != null ? topic : ""; 
  this.commandType = CommandType.valueOf("HELP"); 

}
 public String execute(GameState gameState) {
     if (this.value.isEmpty()) {
            return "Welcome to the game!\n"
                   +"Available commands:\n"
                   + "MOVE [direction]\n"
                   + "GET \n"
                   + "DROP\n"
                   + "HELP\n";
        }

        String topic = this.value != null ? this.value.toLowerCase() : ""; // Convert to lowercase for case-insensitive comparison

        switch (topic) {
            case "move":
                return "MOVE Command: Use the 'move' command to move in the specified direction. \n"
                       + "You can move between rooms by using directions: north, east, west, and south.\n";

            case "get":
                return "GET - Pick up an item from the current room.\n"
                       + "Use the item's name to pick it up.\n";

            case "drop":
                return "DROP - Drop an item in the current room.\n"
                       + "Specify the item's name to drop it.\n";

            case "help":
                return "HELP - Show this help message.\n";

            default:
                return "No help available for the topic: " + this.value;
        }
    }

 public String toString() {   

            return "HELP" + this.value; 

                }
 }





             
                    