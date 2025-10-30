// ConsumerPackage/BillingServiceConsumer.java
package ConsumerPackage;

import com.rabbitmq.client.*;

public class BillingServiceConsumer {
    private static final String QUEUE_NAME = "billingQueue";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("[*] Service de Facturation en attente de notifications...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println("Facture générée pour : " + message);
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
        Thread.currentThread().join();
    }
}