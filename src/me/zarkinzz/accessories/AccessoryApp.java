package zarkinzz.accessories;

import zarkinzz.Application;
import zarkinzz.accessories.factories.MouseFactory;
import zarkinzz.accessories.factories.KeyboardFactory;
import zarkinzz.accessories.factories.interfaces.AccessoryFactory;

// The AccessoryApp class implements the Application interface and runs the accessory creation logic.
public class AccessoryApp implements Application {


    // The start method is called to begin the process of creating accessories.
    @Override
    public void start() {
        AccessoryFactory accessoryFactory;// Declare a variable to hold the factory that will create accessories.

        // Create a keyboard accessory using the KeyboardFactory.
        accessoryFactory = new KeyboardFactory();
        accessoryFactory.createAccessory();

        // Create a mouse accessory using the MouseFactory.
        accessoryFactory = new MouseFactory();
        accessoryFactory.createAccessory();
    }

}
