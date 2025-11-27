package tn.sfax.jms;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;
import javax.jms.MessageProducer;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {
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

            // Créer un topic
            Topic topic = session.createTopic("MY_TOPIC");

            // Créer le producteur
            MessageProducer producer = session.createProducer(topic);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            // Créer et envoyer un message
            TextMessage message = session.createTextMessage("Hello World! From: Rahma Belarbi");
            producer.send(message);
            System.out.println("Message envoyé : " + message.getText());

            // Fermer session et connexion
            session.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
