package zarkinzz.gui.models;

import zarkinzz.gui.models.interfaces.Button;
import zarkinzz.gui.models.interfaces.Checkbox;
import zarkinzz.gui.models.interfaces.GUIFactory;

public class App {

    private final Button button;
    private final Checkbox checkbox;

    public App(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.paint();
        checkbox.paint();
    }

}
