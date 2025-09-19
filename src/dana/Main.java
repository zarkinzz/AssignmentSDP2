package dana;

import dana.adaptee.ImperialLengthService;
import dana.adapter.LengthAdapter;
import dana.client.ConverterClient;

public class Main {

    public static void main(String[] args) {
        ImperialLengthService imperialLengthService = new ImperialLengthService();

        LengthAdapter lengthAdapter = new LengthAdapter(imperialLengthService);

        ConverterClient client = new ConverterClient(lengthAdapter);
        client.demo();
    }

}