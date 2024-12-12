package org.uob.a2.gameobjects;

public class Equipment extends GameObject implements Usable {

protected UseInformation useInformation; 

    
public Equipment(String id, String name, String description, boolean hidden, UseInformation useInformation)  {

    super(id, name, description, hidden); 
    
    this.useInformation = useInformation; 

    }




public void setUseInformation(UseInformation useInformation) {
    
    this.useInformation = useInformation;
    }


public UseInformation getUseInformation() {

    return useInformation; 
}
    
public String use(GameObject target, GameState gameState) {

    /* gameState.getMap().getCurrentRoom().getItem(useInformation.getResult()).setHidden(false); 

    return useInformation.getMessage(); */

    String resultMessage = useInformation.getMessage();

        
        Item resultItem = gameState.getMap().getCurrentRoom().getItem(useInformation.getResult());
        Feature targetItem = gameState.getMap().getCurrentRoom().getFeature(useInformation.getTarget());
    System.out.println("test result:" + useInformation.getResult());    
    System.out.println("test target:" + targetItem);
    System.out.println("test msg:" + resultMessage);

        

        if (resultItem != null && targetItem != null && targetItem == target ) {
        
            resultItem.setHidden(false);  

            
            return resultMessage;
        
        } else {
            
            return "The item " + useInformation.getResult() + " is not in this room.";
}
}


    /**
     * Returns a string representation of this equipment, including the attributes inherited from {@code GameObject}
     * and the associated use information.
     *
     * @return a string describing the equipment
     */
    @Override
    public String toString() {
        return super.toString() + ", useInformation=" + useInformation;
    }
}
