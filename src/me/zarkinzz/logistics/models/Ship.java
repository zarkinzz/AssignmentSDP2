package zarkinzz.logistics.models;

import zarkinzz.logistics.models.interfaces.Transport;

public class Ship implements Transport {

    @Override
    public void deliver() {
        System.out.println("Delivering by sea in a ship.");
    }

}