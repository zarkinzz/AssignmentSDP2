package zarkinzz.logistics.factories;

import zarkinzz.logistics.models.interfaces.Transport;

public abstract class Logistics {

    protected abstract Transport createTransport();

    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }

}