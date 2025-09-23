package zarkinzz.gui.models;

import zarkinzz.gui.models.interfaces.Checkbox;

public class WindowsCheckbox implements Checkbox {

    @Override
    public void paint() {
        System.out.println("Render a checkbox in Windows style.");
    }

}