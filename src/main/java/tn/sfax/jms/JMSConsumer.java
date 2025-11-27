package tn.sfax.jms;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import javax.jms.MessageListener;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSConsumer {
    public static void main(String[] args) {
        String brokerURL = "tcp://localhost:61616";
        try {
            // Créer la connection factory
            ConnectionFactory factory = new ActiveMQConnectionFactory(brokerURL);

            // Créer et démarrer la connexion
            Connection connection = factory.createConnection();
            connection.start();

            // Créer la session (transactionnelle, auto-acknowledge)
            Session session = connection.createSession(true, Session.AUTO_ACKNOWLEDGE);

            // Créer le topic
            Topic topic = session.createTopic("MY_TOPIC");

            // Créer le consumer
            MessageConsumer consumer = session.createConsumer(topic);

            // Listener pour réception asynchrone
            consumer.setMessageListener(new MessageListener() {
                @Override
                public void onMessage(Message message) {
                    if (message instanceof TextMessage) {
                        try {
                            TextMessage textMessage = (TextMessage) message;
                            System.out.println("Message reçu : " + textMessage.getText());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });

            System.out.println("Consumer prêt, en attente des messages...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
