import com.eslab.sensors.NfcReader;
import org.eclipse.paho.client.mqttv3.IMqttClient;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class Main {
    public static void main(String args[]){
        String broker = "tcp://127.0.0.1:1883";
        String clientId = "subscriber-1";
        String topic = "test/topic";

        try{
            IMqttClient client = new MqttClient(broker, clientId);
            MqttConnectOptions options = new MqttConnectOptions();
            options.setCleanSession(true);

            client.connect(options);

            client.subscribe(topic, (t, msg) -> {
                int data = (int) NfcReader.create().put_payload(msg.getPayload()).get_data();
            });

            System.out.println("ready to get message");
        }catch(MqttException e){
            e.printStackTrace();
        }
    }
}