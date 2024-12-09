package org.uob.a2.parser;

import java.util.ArrayList;

import org.uob.a2.commands.*;

/**
 * The {@code Parser} class processes a list of tokens and converts them into {@code Command} objects
 * that can be executed by the game.
 * 
 * <p>
 * The parser identifies the type of command from the tokens and creates the appropriate command object.
 * If the command is invalid or incomplete, a {@code CommandErrorException} is thrown.
 * </p>
 */
public class Parser {

    private ArrayList<Token> tokens = new ArrayList<>(); 

    public Parser() {}


 public Command parse(ArrayList<Token> tokens) throws CommandErrorException {
    if(tokens == null || tokens.isEmpty()) {
        throw new CommandErrorException("Please enter a valid command"); 
    }

        Token commandToken = tokens.get(0);
        String commandType = commandToken.getValue().toLowerCase();

     String argument = "";
     
     if(tokens.size() > 1) {
         StringBuilder command = new StringBuilder(); 
      for(int i = 1; i < tokens.size(); i++) {
       Token token = tokens.get(i);

           if(token.getTokenType() == TokenType.VAR || token.getTokenType() == TokenType.PREPOSITION) {
              command.append(token.getValue()).append(" ");
      }
    }

      
         argument = command.toString().trim(); 

     }
     
switch (commandType) {

    case "look":
        return new Look(argument);

    case "move":
        if (argument.isEmpty()) {
        throw new CommandErrorException("MOVE command requires a direction.");
        }
        return new Move(argument); 

    case "drop":
        if (argument.isEmpty()) {
        throw new CommandErrorException("DROP command requires an item.");
        }
        return new Drop(argument); 
       
    case "get":
        if (argument.isEmpty()) {
        throw new CommandErrorException("GET command requires an item.");
        }
        return new Get(argument); 
        
    case "help":
        return new Help(argument); 

    case "quit":
        return new Quit(argument); 

        default:

        throw new CommandErrorException("Unknown command: " + commandType); 
}
 }
     

}
