package zarkinzz.gui.models;

import zarkinzz.gui.models.interfaces.Button;

public class WindowsButton implements Button {

    @Override
    public void paint() {
        System.out.println("Render a button in Windows style.");
    }

}
