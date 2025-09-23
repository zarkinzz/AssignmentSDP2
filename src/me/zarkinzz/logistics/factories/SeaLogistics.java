package zarkinzz.logistics.factories;

import zarkinzz.logistics.models.Ship;
import zarkinzz.logistics.models.interfaces.Transport;

public class SeaLogistics extends Logistics {

    @Override
    protected Transport createTransport() {
        return new Ship();
    }

}