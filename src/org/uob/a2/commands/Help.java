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

  private String Topic; 


    public Help(String topic) {

   this.value = topic; 
  this.commandType = CommandType.valueOf("HELP"); 

}
 public String execute(GameState gameState) {

     String topic = this.value.toLowerCase(); 

     System.out.println("Welcome to the game!"); 

     switch (topic) {
         case "move":
             return " MOVE Command: use the 'move' command to move in the specified direction \n"
                    + "You can move between rooms by using directions north, east, west and south\n";
  
           case "get": 
             return "GET get an item from current room\n"
                     + "To pick up item, use it's name\n"; 


         case "drop":
             return "DROP [item] - drop an item in current room\n"
                   + "To drop an item, specify name\n";

         case "help": 
                 return "HELP - show this message\n";

         case "":
             return "Available commands:\n"
                    + "MOVE [direction]\n"
                    + "GET [item]\n"
                    + "DROP [item]\n"
                    + "HELP\n";
         default:
             return "No help available for the topic: unknown"; 
        }
 }

        public String toString() {   

            return "HELP" + this.value; 

                }
 }





             
                    