package zarkinzz.gui.models;

import zarkinzz.gui.models.interfaces.Button;

public class MacButton implements Button {

    @Override
    public void paint() {
        System.out.println("Render a button in macOS style.");
    }

}
