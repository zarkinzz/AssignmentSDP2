package zarkinzz;

import zarkinzz.accessories.AccessoryApp; // Import GuiApp to handle the graphical interface (GUI)
import zarkinzz.logistics.LogisticsApp; // Import LogisticsApp to manage logistics tasks

public class Main {

    public static void main(String[] args) {

        AccessoryApp accessoryApp = new AccessoryApp(); // Create a GuiApp object (for the graphical interface)
        accessoryApp.start();

        LogisticsApp logisticsApp = new LogisticsApp(); // Create a LogisticsApp object (for logistics tasks)
        logisticsApp.start(); // Run the logistics application

    }

}