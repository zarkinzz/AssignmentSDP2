package zarkinzz.logistics.models;

import zarkinzz.logistics.models.interfaces.Transport;

public class Truck implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering by land in a truck.");
    }

}