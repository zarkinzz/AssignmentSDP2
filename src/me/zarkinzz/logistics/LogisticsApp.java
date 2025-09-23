package zarkinzz.logistics;

import zarkinzz.Application;
import zarkinzz.logistics.factories.Logistics;
import zarkinzz.logistics.factories.RoadLogistics;
import zarkinzz.logistics.factories.SeaLogistics;

public class LogisticsApp implements Application {

    @Override
    public void start() {
        Logistics logistics;

        logistics = new RoadLogistics();
        logistics.planDelivery(); // Delivering by land in a truck.

        logistics = new SeaLogistics();
        logistics.planDelivery(); // Delivering by sea in a ship.
    }

}
