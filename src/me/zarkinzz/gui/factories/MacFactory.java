package zarkinzz.gui.factories;

import zarkinzz.gui.models.MacButton;
import zarkinzz.gui.models.MacCheckbox;
import zarkinzz.gui.models.interfaces.Button;
import zarkinzz.gui.models.interfaces.Checkbox;
import zarkinzz.gui.models.interfaces.GUIFactory;

public class MacFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }

}
