package org.uob.a2.commands;

import org.uob.a2.gameobjects.GameState;

public class StatusMap extends Command {

    public StatusMap() {
    }

    @Override
    public String execute(GameState gameState) {
        return gameState.getMap().displayMap(); // Assumes displayMap returns a String
    }

    @Override
    public String toString() {
        return "STATUS MAP";
    }
}