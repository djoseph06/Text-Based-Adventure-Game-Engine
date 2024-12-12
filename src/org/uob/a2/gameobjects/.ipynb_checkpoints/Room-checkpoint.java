package org.uob.a2.gameobjects;

import java.util.ArrayList;

/**
 * Represents a room in the game, which is a type of {@code GameObject}.
 * 
 * <p>
 * Rooms can have items, equipment, features, and exits. They also manage navigation
 * and interactions within the game world.
 * </p>
 */
public class Room extends GameObject{

private String nextRoom; 
private ArrayList<Item> items;
private ArrayList<Equipment> equipment;
private ArrayList<Feature> features; 
private ArrayList<Exit> exits; 
private ArrayList<GameObject> all;


    public Room(String id, String name, String description, boolean hidden)  {

    super(id, name, description, hidden);  

        this.items = new ArrayList<Item>(); 
        this.equipment = new ArrayList<Equipment>();
        this.exits = new ArrayList<Exit>();
        this.features = new ArrayList<Feature>();
        this.all = new ArrayList<GameObject>();  
    }


public ArrayList<Exit> getExits() {

    return exits; 
}

 public Exit getExitByDirection(String direction) {
    for (Exit exit : exits) {
        if (exit.getDirection() != null && exit.getDirection().equalsIgnoreCase(direction)) {
            return exit;
        }
    }
    return null;
}

public void addExit(Exit exit) {

    exits.add(exit); 
}

public ArrayList<Item> getItems() {

    return items; 
}

public Item getItem(String id) { 
 for(Item item : items) {
        if(item.getId().equalsIgnoreCase(id)){

            return item; 
                
                }
  } 
    
    return null; 
     
}

public Item getItemByName(String name) {
   for (Item item : items) {
   if (item.getName().equalsIgnoreCase(name)) {
                
       return item;
            }
        }
        return null;
    }

    
public ArrayList<Equipment> getEquipments()  {

    return equipment; 
}

public Equipment getEquipmentByName(String name)  {
    for (Equipment equipment : equipment) {
        if (equipment.getName().equalsIgnoreCase(name))  {
            
            return equipment;  
        }
    
}
            
        return null; 
            
}

public Feature getFeatureByName(String name) {
    for(Feature feature : features) {
        if(feature.getName().equals(name)) {
            
            return feature;

        }
  
    }
            
            return null; 

        }

public Equipment getEquipment(String id){
 for(Equipment equipment : equipment) {
    if(equipment.getId().equals(id)) {

        return equipment; 
    }
}
    


     return null;
}


public Exit getExit(String id) {
for(Exit exit : exits) {
    if(exit.getId().equals(id)) {
         
        return exit; 
    }
}
    return null; 
}
    
public void addEquipment(Equipment equipment) {
    this.equipment.add(equipment); 
}

public void removeEquipment(Equipment equipment) {
     this.equipment.remove(equipment); 
 }

public Feature getFeature(String id) {
    for(Feature feature : features) {
    if(feature.getId().equals(id)) {

        return feature; 
    }
} 
return null; 

}


public void addItem(Item item) {
    items.add(item); 
}    
    
    public void removeItem(Item item) {
        items.remove(item);
         
    }

public ArrayList<Feature> getFeatures() {

    return features; 
}

public ArrayList<GameObject> getAll() {

    return all; 
}
    
public void addFeature(Feature feature) {

    features.add(feature); 
}
    
public boolean hasItem(String itemName) {
    for(Item item : items) {
    if(item.getName().equalsIgnoreCase(itemName)){

return true;

   } 
}
    
 return false; 
}

public boolean hasEquipment(String name) {
    for(Equipment equipment : equipment) {
        if(equipment.getName().equalsIgnoreCase(name)){
        
            return true;
        }
    }

        return false;
}

    /**
     * Returns a string representation of the room, including its contents and description.
     *
     * @return a string describing the room
     */
    @Override
    public String toString() {
        String out = "[" + id + "] Room: " + name + "\nDescription: " + description + "\nIn the room there is: ";
        for (Item i : this.items) {
            out += i + "\n";
        }
        for (Equipment e : this.equipment) {
            out += e + "\n";
        }
        for (Feature f : this.features) {
            out += f + "\n";
        }
        for (Exit e : this.exits) {
            out += e + "\n";
        }
        return out + "\n";
    }
}
