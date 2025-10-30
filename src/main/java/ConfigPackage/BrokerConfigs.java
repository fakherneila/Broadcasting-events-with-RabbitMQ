// ConfigPackage/BrokerConfigs.java
package ConfigPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class BrokerConfigs {

    private static final String EXCHANGE_NAME = "notificationExchange";
    private static final String[] QUEUES = {
            "billingQueue",
            "deliveryQueue",
            "inventoryQueue"
    };

    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // 1. Créer un échange de type FANOUT
            channel.exchangeDeclare(EXCHANGE_NAME, "fanout", true);

            // 2. Créer les 3 files d'attente
            for (String queue : QUEUES) {
                channel.queueDeclare(queue, true, false, false, null);
                // 3. Lier chaque file à l’échange
                channel.queueBind(queue, EXCHANGE_NAME, "");
                System.out.println("File '" + queue + "' liée à l’échange '" + EXCHANGE_NAME + "'");
            }

            System.out.println("\nConfiguration terminée avec succès !");
            System.out.println("Échange : " + EXCHANGE_NAME + " (type fanout)");
            System.out.println("Files créées : " + String.join(", ", QUEUES));
        }
    }
}