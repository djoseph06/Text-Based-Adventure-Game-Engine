package org.uob.a2;

import java.util.Scanner;

import org.uob.a2.commands.*;
import org.uob.a2.gameobjects.*;
import org.uob.a2.parser.*;
import org.uob.a2.utils.*;

/**
 * Main class for the game application. Handles game setup, input parsing, and game execution.
 * 
 * <p>
 * This class initializes the game state, reads user input, processes commands, and maintains the game loop.
 * </p>
 */
public class Game {

    private static GameState gameState;       // Game state instance
    private static Parser parser;             // Parser for processing commands
    private static Tokeniser tokeniser;       // Tokeniser for splitting input into tokens
    private static boolean isGameRunning;     // Controls the game loop

    /**
     * Main entry point for the game.
     */
    public static void main(String[] args) {
        setup();
        start();
    }

    /**
     * Sets up the game by initializing the game state, parser, and tokeniser.
     * Loads the game data from a file.
     */
    public static void setup() {
        System.out.println("Setting up the game...");

        try {
            // Initialize the parser and tokeniser
            parser = new Parser();
            tokeniser = new Tokeniser();

            // Load the game state from the game configuration file
            gameState = GameStateFileParser.parse("data/Game.txt");

            isGameRunning = true; // Mark the game as running
            System.out.println("Game setup complete. Welcome to the Adventure Game!");
        } catch (Exception e) {
            System.err.println("Error during setup: " + e.getMessage());
            e.printStackTrace();
            isGameRunning = false; // Prevent the game from starting if setup fails
        }
    }

    /**
     * Starts the game loop, reading player input and processing commands.
     */
    public static void start() {
        if (!isGameRunning) {
            System.out.println("Game cannot start due to setup errors.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Type your commands to play the game. Type 'quit' to exit.");

        while (isGameRunning) {
            System.out.print(">> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("quit")) {
                isGameRunning = false;
                System.out.println("You have quit the game. Thanks for playing!");
                break;
            }

            try {
                // Tokenise the input
                tokeniser.tokenise(input);
                // Parse tokens into a command
                Command command = parser.parse(tokeniser.getTokens());
                // Execute the command and display the result
                turn(command);
            } catch (CommandErrorException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Game Over!");
    }

    /**
     * Processes a single game turn by executing the given command.
     *
     * @param command the command to execute
     */
    public static void turn(Command command) {
        if (command != null) {
            String result = command.execute(gameState);
            System.out.println(result);
        } else {
            System.out.println("Invalid command.");
        }
    }
}
    








