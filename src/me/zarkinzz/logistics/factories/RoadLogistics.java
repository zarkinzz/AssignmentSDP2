package zarkinzz.logistics.factories;

import zarkinzz.logistics.factories.interfaces.LogisticsFactory;
import zarkinzz.logistics.models.Truck;
import zarkinzz.logistics.models.interfaces.Transport;

// The RoadLogistics class implements the LogisticsFactory interface to create road transport (truck).
public class RoadLogistics implements LogisticsFactory {

    // The createTransport method creates and returns a new Truck object.
    @Override
    public Transport createTransport() {
        // Create a new instance of Truck and return it as the transport.
        return new Truck();
    }

}