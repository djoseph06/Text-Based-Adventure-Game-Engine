package org.uob.a2.commands;

// import org.uob.a2.gamestate.GameState;
import org.uob.a2.gameobjects.*;

public class Combine extends Command {

    private final String item1;
    private final String item2;

    public Combine(String item1, String item2) {
        
        this.item1 = item1;
        this.item2 = item2;
        this.commandType = commandType.valueOf("COMBINE");
    }

    @Override
    public String execute(GameState gameState) {
        Player player = gameState.getPlayer();

        if (!player.hasItem(item1) || !player.hasItem(item2)) {
            return "You need both " + item1 + " and " + item2 + " to combine them.";
        }

        // Logic to combine items
        player.removeItemByName(item1);
        player.removeItemByName(item2);

Item newItem = new Item("combinedItem", "Combined Item", "A new item created by combining " + item1 + " and " + item2 + ".", false);
        player.addItem(newItem);

        return "You have combined " + item1 + " and " + item2 + " to create " + newItem.getName() + ".";
    }

    @Override
    public String toString() {
        return "COMBINE " + item1 + " " + item2;
    }
}
