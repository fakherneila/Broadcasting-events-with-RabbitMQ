package ConsumerPackage;

import com.rabbitmq.client.*;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class RabbitConsumer {

    private static final String QUEUE_NAME = "Welcome-Queue";

    public static void main(String[] args) throws IOException, TimeoutException {

        // --- CONFIGURATION DU CONSUMER - SUBSCRIBER (abonné RabbitMQ) ---

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        // Message informatif pour indiquer que le consommateur attend des messages
        System.out.println("I'm waiting for new messages...\n");

        // 1. La méthode basicConsume permet d'écouter une file d'attente existante (ici "Welcome-Queue")
        String queue_name = "Welcome-Queue";

        channel.basicConsume(queue_name, true,
                (consumerTag, message) -> {
                    // Conversion du message reçu (bytes) en texte lisible
                    String receivedMessage = new String(message.getBody(), "UTF-8");
                    System.out.println("A message has been received : \n\"" + receivedMessage + "\"");
                },
                consumerTag -> {
                    // Rien à faire si le consommateur est annulé
                    System.out.println("Consumer " + consumerTag + " cancelled.");
                });

        // Garder le programme en vie pour continuer à écouter
        System.out.println(" [*] Waiting for messages. Press CTRL+C to exit.");
        try {
            Thread.currentThread().join();
        } catch (InterruptedException ignored) {}
    }
}