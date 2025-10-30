
package ProducerPackage;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.concurrent.TimeoutException;

public class NotificationProducer {

    private static final String EXCHANGE_NAME = "notificationExchange";

    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            String message = "COMMANDE VALIDÉE - ID: CMD-2025-" + System.currentTimeMillis() +
                    " | Heure: " + LocalDateTime.now();

            // Envoyer au FANOUT exchange → diffusé à TOUTES les files
            channel.basicPublish(EXCHANGE_NAME, "", null, message.getBytes());

            System.out.println("Notification diffusée :");
            System.out.println("   \"" + message + "\"");
            System.out.println("   → billingQueue, deliveryQueue, inventoryQueue");
        }
    }
}