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

public Parser() {}

    public Command parse(ArrayList<Token> tokens) throws CommandErrorException {
        if (tokens == null || tokens.isEmpty()) {
            throw new CommandErrorException("Please enter a valid command");
        }

        Token commandToken = tokens.get(0);

        // Ensure commandToken has a valid value
        if (commandToken.getValue() == null) {
            throw new CommandErrorException("Command token value is null.");
        }

        String commandType = commandToken.getValue().toLowerCase(); // Use the token's value in lowercase

        String argument = "";

        if (tokens.size() > 1) {
            StringBuilder command = new StringBuilder();
            for (int i = 1; i < tokens.size(); i++) {
                Token token = tokens.get(i);

                // Ensure that the token has a valid value
                if (token.getValue() == null) {
                    throw new CommandErrorException("Token value is null at position " + i);
                }

                // Collect the argument if it's a VAR or PREPOSITION token
                if (token.getTokenType() == TokenType.VAR || token.getTokenType() == TokenType.PREPOSITION) {
                    command.append(token.getValue()).append(" ");
                }
            }

            argument = command.toString().trim();
        }

        switch (commandType) {
            case "look":
                return new Look(argument);

            case "move":
                System.out.println("MOVE command: argument = " + argument);
                if (argument.isEmpty()) {
                    throw new CommandErrorException("MOVE command requires a direction.");
                }
                return new Move(argument);

            case "drop":
                System.out.println("DROP command: argument = " + argument);
                if (argument.isEmpty()) {
                    throw new CommandErrorException("DROP command requires an item.");
                }
                return new Drop(argument);

            case "get":
                System.out.println("GET command: argument = " + argument);
                if (argument.isEmpty()) {
                    throw new CommandErrorException("GET command requires an item.");
                }
                return new Get(argument);

            case "use":
                return parseUse(tokens);

            case "help":
                return new Help(argument);

            case "quit":
                return new Quit();

            default:
                throw new CommandErrorException("Unknown command: " + commandType);
        }
    }

    private Command parseUse(ArrayList<Token> tokens) throws CommandErrorException {
        if (tokens.size() < 4) {
            throw new CommandErrorException("USE command requires an item, a preposition, and a target.");
        }

        // Ensure tokens have valid values
        String item = tokens.get(1).getValue();
        Token preposition = tokens.get(2);
        String target = tokens.get(3).getValue();

        if (item == null || target == null || preposition == null || preposition.getTokenType() != TokenType.PREPOSITION) {
            throw new CommandErrorException("USE command syntax is invalid. Ensure item, preposition, and target are provided.");
        }

        return new Use(item, target);
    }
}
     


