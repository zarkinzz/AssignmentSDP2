package zarkinzz.logistics.factories;

import zarkinzz.logistics.models.Truck;
import zarkinzz.logistics.models.interfaces.Transport;

public class RoadLogistics extends Logistics {

    @Override
    protected Transport createTransport() {
        return new Truck();
    }

}