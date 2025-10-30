// ConsumerPackage/DeliveryServiceConsumer.java
package ConsumerPackage;

import com.rabbitmq.client.*;

public class DeliveryServiceConsumer {
    private static final String QUEUE_NAME = "deliveryQueue";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("[*] Service de Livraison en attente de commandes...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println("Préparation de livraison pour : " + message);
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
        Thread.currentThread().join();
    }
}