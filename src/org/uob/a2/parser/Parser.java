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


    /**
     * Parses a list of tokens into a Command object.
     *
     * @param tokens the list of tokens to parse
     * @return the corresponding Command object
     * @throws CommandErrorException if the input tokens are invalid
     */
    public Command parse(ArrayList<Token> tokens) throws CommandErrorException {
        if (tokens == null || tokens.isEmpty()) {
            throw new CommandErrorException("No command entered.");
        }

        Token firstToken = tokens.get(0); // Command type token
        String argument = null;

        // Check for additional arguments
        if (tokens.size() > 1) {
            argument = tokens.get(1).getValue();
        }

        // Determine command type and validate arguments
        switch (firstToken.getTokenType()) {

            case MOVE:
                validateTokenCount(tokens, 2, "MOVE command requires a direction.");
                return new Move(argument);

            case GET:
                validateTokenCount(tokens, 2, "GET command requires an item name.");
                return new Get(argument);

            case DROP:
                validateTokenCount(tokens, 2, "DROP command requires an item name.");
                return new Drop(argument);

            case USE:
                validateTokenCount(tokens, 4, "USE command requires an item and a target.");
                String item = tokens.get(1).getValue();
                String preposition = tokens.get(2).getValue();
                String target = tokens.get(3).getValue();

                if (!preposition.equalsIgnoreCase("on")) {
                    throw new CommandErrorException("USE command format: USE <item> on <target>.");
                }
                return new Use(item, target);

            case LOOK:
                // LOOK command optionally takes a target argument
                return new Look(argument);

            case HELP:
                // HELP command optionally takes a topic
                return new Help(argument);

            case STATUS:
                
                return new Status(argument);

            case QUIT:
                return new Quit();

            default:
                throw new CommandErrorException("Unknown command: " + firstToken.getValue());
        }
    }

    /**
     * Validates the number of tokens in the input.
     *
     * @param tokens       the list of tokens
     * @param expectedSize the expected number of tokens
     * @param errorMessage the error message to throw if validation fails
     * @throws CommandErrorException if the token count is incorrect
     */
    private void validateTokenCount(ArrayList<Token> tokens, int expectedSize, String errorMessage) throws CommandErrorException {
        if (tokens.size() < expectedSize) {
            throw new CommandErrorException(errorMessage);
        }
    }
}
     


