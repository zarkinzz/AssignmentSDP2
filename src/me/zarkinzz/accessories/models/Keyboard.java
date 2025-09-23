package zarkinzz.accessories.models;

import zarkinzz.accessories.models.interfaces.Accessory;

// The Keyboard class implements the Accessory interface and defines how a keyboard is created.
public class Keyboard implements Accessory {

    // The create method is implemented to specify how a keyboard is created.
    @Override
    public void create() {
        System.out.println("Created keyboard"); // This message is printed when a keyboard is created.

    }

}
