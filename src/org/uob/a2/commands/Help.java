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

 private String value; // Topic for specific help

    public Help(String topic) {
        this.value = (topic != null) ? topic : ""; // Ensure null is handled
        this.commandType = CommandType.valueOf("HELP");
    }

    @Override
    public String execute(GameState gameState) {
        // General help message (when no topic is specified)
        if (this.value.isEmpty()) {
            return "Welcome to the game!\n" +
                   "Available commands:\n" +
                   "- MOVE [direction]: Move to a specified direction (e.g., north, east).\n" +
                   "- GET [item]: Pick up an item from the room.\n" +
                   "- DROP [item]: Drop an item into the current room.\n" +
                   "- HELP [topic]: Show help for a specific command.\n" +
                   "- STATUS: Showing player status.\n" +
                   "- QUIT: Quit the game.\n";
        }

        // Specific help topics
        switch (this.value.toLowerCase()) {
            case "move":
                return "MOVE Command:\n" +
                       "Use 'move [direction]' to move to a specified connected room (e.g., north, east).";
            case "get":
                return "GET Command:\n" +
                       "Use 'get [item]' to pick up an item from the current room.";
            case "drop":
                return "DROP Command:\n" +
                       "Use 'drop [item]' to drop an item into the current room.";
            case "help":
                return "HELP Command:\n" +
                       "Use 'help [topic]' to display help for a specific command.";
            default:
                return "No help available for the topic: " + this.value;
        }
    }

    @Override
    public String toString() {
        return "HELP " + (this.value.isEmpty() ? "" : "" + this.value);
    }
}



             
                    