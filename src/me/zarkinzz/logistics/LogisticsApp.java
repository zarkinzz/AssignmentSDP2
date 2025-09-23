package zarkinzz.logistics;

import zarkinzz.Application;
import zarkinzz.logistics.factories.RoadLogistics;
import zarkinzz.logistics.factories.interfaces.LogisticsFactory;

public class LogisticsApp implements Application {

    @Override
    public void start() {
        LogisticsFactory logistics;

        // Create an instance of RoadLogistics (for land delivery) and plan the delivery
        logistics = new RoadLogistics();
        logistics.createTransport(); // Delivering by land in a truck.

    }

}
