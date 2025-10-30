// ConsumerPackage/InventoryServiceConsumer.java
package ConsumerPackage;

import com.rabbitmq.client.*;

public class InventoryServiceConsumer {
    private static final String QUEUE_NAME = "inventoryQueue";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("[*] Service de Stock en attente de mises à jour...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println("Mise à jour du stock pour : " + message);
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
        Thread.currentThread().join();
    }
}