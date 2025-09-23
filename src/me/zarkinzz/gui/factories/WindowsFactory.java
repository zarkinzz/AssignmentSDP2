package zarkinzz.gui.factories;

import zarkinzz.gui.models.WindowsButton;
import zarkinzz.gui.models.WindowsCheckbox;
import zarkinzz.gui.models.interfaces.Button;
import zarkinzz.gui.models.interfaces.Checkbox;
import zarkinzz.gui.models.interfaces.GUIFactory;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }

}