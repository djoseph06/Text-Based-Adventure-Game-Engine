package org.uob.a2.gameobjects;

/**
 * Represents an exit in the game, allowing the player to move from one room to another.
 * 
 * <p>
 * Exits have a destination (next room), a description, and can be hidden or visible based on game logic.
 * </p>
 */
public class Exit extends GameObject {

    private String nextRoom; 
    
    private String direction; 

    public Exit(String id, String name, String description, String nextRoom, boolean hidden) { 

    super(id, name, description, hidden);  

        this.nextRoom = nextRoom;
        this.direction = direction; 
    }

public String getDirection() {
    return direction;
    }

public String getNextRoom() {

    return nextRoom; 
}

public void setDirection(String direction) {
        this.direction = direction;
    }




   

    /**
     * Returns a string representation of the exit, including attributes inherited from {@code GameObject}
     * and the identifier of the next room.
     *
     * @return a string describing the exit
     */
    @Override
    public String toString() {
        return super.toString() + ", nextRoom=" + nextRoom;
    }
}
