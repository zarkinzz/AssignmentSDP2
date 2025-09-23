package zarkinzz.accessories.models;

import zarkinzz.accessories.models.interfaces.Accessory;

// The Mouse class implements the Accessory interface and defines how a mouse is created.
public class Mouse implements Accessory {

    @Override
    public void create() {
        System.out.println("Created mouse.");}// This message is printed when a mouse is created.


}
