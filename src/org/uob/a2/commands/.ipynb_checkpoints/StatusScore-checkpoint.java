package org.uob.a2.commands;

import org.uob.a2.gameobjects.GameState;

public class StatusScore extends Command {

    public StatusScore() {
        // super(null, null); // No CommandType association
    }

    @Override
    public String execute(GameState gameState) {
        return "Your current score is: " + gameState.getPlayer().getScore();
    }

    @Override
    public String toString() {
        return "STATUS SCORE";
    }
}