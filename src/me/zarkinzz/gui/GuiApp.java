package zarkinzz.gui;

import zarkinzz.Application;
import zarkinzz.gui.factories.MacFactory;
import zarkinzz.gui.factories.WindowsFactory;
import zarkinzz.gui.models.App;
import zarkinzz.gui.models.interfaces.GUIFactory;

public class GuiApp implements Application {

    @Override
    public void start() {
        GUIFactory factory;

        factory = new WindowsFactory();
        App winApp = new App(factory);
        winApp.renderUI();

        factory = new MacFactory();
        App macApp = new App(factory);
        macApp.renderUI();
    }

}
