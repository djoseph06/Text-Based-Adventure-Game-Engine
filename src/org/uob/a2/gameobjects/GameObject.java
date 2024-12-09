package org.uob.a2.gameobjects;

/**
 * Represents a generic game object that can be part of the game world.
 * 
 * <p>
 * Game objects have a name, description, unique identifier, and visibility state.
 * This abstract class serves as a base for more specific types of game objects.
 * </p>
 */
public abstract class GameObject {

    protected String name; 
    protected String description; 
    protected boolean hidden; 
    protected String id; 
    
 
  
   public GameObject(String id, String name, String description, boolean hidden) {
    
        this.name = name; 
        this.description = description;
        this.hidden = hidden;
        this.id = id; 

   }

    public GameObject () { 
    } 

    public void setName(String name) {
        
        this.name = name; 
    }

    public String getName() {

        return name; 
    }

    public String getId() {

        return id; 
    }

    public void setDescription(String description) {

        this.description = description; 
    }

    public String getDescription() {

        return description; 
    }

    public void setHidden(boolean hidden) {

        this.hidden = hidden; 
    
    }

    public boolean getHidden() {

        return hidden; 
    }

  
    /**
     * Returns a string representation of the game object, including its ID, name,
     * description, and visibility state.
     *
     * @return a string describing the game object
     */
    @Override
    public String toString() {
        return "GameObject {" +
               "id='" + id + '\'' +
               ", name='" + name + '\'' +
               ", description='" + description + '\'' +
               ", hidden=" + hidden +
               '}';
    }
}
