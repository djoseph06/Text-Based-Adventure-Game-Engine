package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents the player in the game, including their name, inventory, and equipment.
 * 
 * <p>
 * The player can carry items and equipment, interact with the game world, and perform
 * actions using their inventory or equipment.
 * </p>
 */
public class Player {

private String name; 
private ArrayList<Item> inventory;
private ArrayList<Equipment> equipment;
private int score; 


public Player() {}

    
public Player(String name) {
    
    this.name = name; 
    this.score = 100; 
    this.inventory = new ArrayList<Item>();
    this.equipment = new ArrayList<Equipment>();
}

    public String getName() {

        return name; 
    } 

public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public void setScore(int score) {
        this.score = score;
    }

public ArrayList<Item> getInventory() {
    
     return inventory; 
 }
    
public boolean hasItem(String itemName)  {
  for(Item item : inventory) {
      if(item.getName().equalsIgnoreCase(itemName)) {

       return true; 
    }
  }
    

        return false; 
}
    
public Item getItem(String itemName) { 
for(Item item : inventory) {
    if(item.getName().equalsIgnoreCase(itemName)) {

 return item;
     }
     
}
    
return null; 
}

    public void removeItemByName(String itemName) { 
        Item found = null;
        for(Item item : inventory) {
            if(item.getName().equalsIgnoreCase(itemName)) {
                 found = item;
                break;
             }
        }
        if (found != null)
        removeItem(found);
    }

 public void addItem(Item item) { 
 inventory.add(item); 
 System.out.println("You picked up: " + item.getName()); 
}

    public void removeItem(Item item) {
        inventory.remove(item);
        System.out.println("You've dropped: " + item.getName()); 
    }

public ArrayList <Equipment> getEquipment() { 
    
    return equipment;  
}
     
 public boolean hasEquipment(String equipmentName) {
    for(Equipment equipment : equipment) {
    if(equipment.getName().equalsIgnoreCase(equipmentName)) {
    
        return true; 
    }
}

    
    return false; 
}       

  public Equipment getEquipment(String equipmentName) {
      for(Equipment equipment : equipment) {
      if(equipment.getName().equalsIgnoreCase(equipmentName)) {

         return equipment; 
      }
}
    
    return null; 
}

public void addEquipment(Equipment equipment) {
    this.equipment.add(equipment); 
System.out.println("You've equipped: " + equipment.getName()); 
}

public void removeEquipment(Equipment equipment) {
     this.equipment.remove(equipment); 
 }
    
    /**
     * Returns a string representation of the player's current state, including their name,
     * inventory, and equipment descriptions.
     *
     * @return a string describing the player, their inventory, and equipment
     */
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("Player Name: " + this.name + "\nInventory:\n");
        for (Item i : this.inventory) {
            out.append("- ").append(i.getDescription()).append("\n");
        }
        out.append("Equipment:\n");
        for (Equipment e : this.equipment) {
            out.append("- ").append(e.getDescription()).append("\n");
        }
        return out.toString();
    }
}
