package org.uob.a2.parser;

import java.util.ArrayList;

/**
 * The {@code Tokeniser} class is responsible for converting a string input into a list of tokens
 * that can be parsed into commands by the game.
 * 
 * <p>
 * The tokeniser identifies keywords, variables, and special symbols, assigning each a {@code TokenType}.
 * </p>
 */
public class Tokeniser {

private ArrayList<Token> tokens; 

public Tokeniser() {}

public ArrayList<Token> getTokens() {

    return tokens; 
    
}
   public String sanitise(String s) {

    return s.trim().toLowerCase(); 
}

    public void tokenise(String s) {

       this.tokens = new ArrayList<>(); 

        s = sanitise(s); 

        String[] words = s.split("\\s+"); 

        for(String word : words) {
            TokenType tokenType = TokenType.VAR; 

   switch(word) {

       case "move": 
           tokenType = TokenType.MOVE;
           break; 
       case "get":
           tokenType = TokenType.GET;
           break; 
       case "drop":
           tokenType = TokenType.DROP; 
           break; 
       case "quit":
           tokenType = TokenType.QUIT; 
           break; 
       case "use":
           tokenType = TokenType.USE; 
           break;
    case "look":
           tokenType = TokenType.LOOK;
          break; 
    case "status":
           tokenType = TokenType.STATUS;
            break;
    case "help":
           tokenType = TokenType.HELP; 
      
       default:
          if ("on".equals(word) || "with".equals(word)) {
                tokenType = TokenType.PREPOSITION;
                    }
            break;
   }

           tokens.add(new Token(tokenType, word));
        }

        // Add the End of Line token
        tokens.add(new Token(TokenType.EOL, ""));
    }
}


           

        

            
    