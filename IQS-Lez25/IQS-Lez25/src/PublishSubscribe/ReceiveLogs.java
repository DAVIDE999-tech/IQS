package PublishSubscribe;

import com.rabbitmq.client.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeoutException;

public class ReceiveLogs {
    private final static String EXCHANGE_NAME = "logs";

    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();
        channel.exchangeDeclare(EXCHANGE_NAME, BuiltinExchangeType.FANOUT); // Definisco esplicitamente l'Exchange
        String queueName = channel.queueDeclare().getQueue(); // La coda me la restituisce RabbitMQ
        channel.queueBind(queueName, EXCHANGE_NAME, "");
        System.out.println("Il nome della coda è: " + queueName);
        System.out.println("Sono in attesa di messaggi.");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Ho ricevuto il messaggio: '" + message +"'");
        };
        channel.basicConsume(queueName, true, deliverCallback, cancelCallback -> {});
    }
}
