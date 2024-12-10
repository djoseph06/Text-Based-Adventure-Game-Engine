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

    private static GameState gameState;        //private fields to create instances. 
    private static Parser parser;
    private static Tokeniser tokeniser;
    private static boolean isGameRunning;

    /**
     * Constructs a new Game instance.
     */
    public Game() {
        // Default constructor (could include additional setup if required)
    }

    /**
     * The main entry point for the game.
   */
    public static void main(String[] args) {
        setup();
        start();
    }

    /**
     * Sets up the game by initializing the game state, scanner, parser, and tokeniser.
     * Loads the game data from a file and prepares the initial state.
     */
    public static void setup() {
        System.out.println("Setting up game");

        try {
            // Initialize the parser and tokeniser
            parser = new Parser();
            tokeniser = new Tokeniser();

            // Load the game state from a file (adjust file path as needed)
            gameState = GameStateFileParser.parse("game.txt");
            boolean isGameRunning = true;

            System.out.println("Game setup complete. Welcome to the Adventure Game!");
        } catch (Exception e) {
            System.err.println("Error during setup: " + e.getMessage());
            e.printStackTrace();
            boolean isGameRunning = false;
        }
    }

    /**
     * Starts the game loop.
     * Continuously reads input, tokenises it, and processes commands until the user decides to quit.
     */
    public static void start() {
        if (!isRunning) {
            System.out.println("Game cannot start due to errors.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Type your commands to play the game. Type 'quit' to exit.");

        while (isRunning) {
            System.out.print(">>");
            String input = scanner.nextLine();

            try {
                // Tokenise the input
                tokeniser.tokenise(input);
                // Parse tokens into a command
                Command command = parser.parse(tokeniser.getTokens());
                // Execute the command
                // turn(command);
            } catch (CommandErrorException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

            
        }









