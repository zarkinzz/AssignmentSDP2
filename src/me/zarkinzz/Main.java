package zarkinzz;

import zarkinzz.gui.GuiApp;
import zarkinzz.logistics.LogisticsApp;

public class Main {

    public static void main(String[] args) {

        GuiApp guiApp = new GuiApp();
        guiApp.start();

        LogisticsApp logisticsApp = new LogisticsApp();
        logisticsApp.start();

    }

}