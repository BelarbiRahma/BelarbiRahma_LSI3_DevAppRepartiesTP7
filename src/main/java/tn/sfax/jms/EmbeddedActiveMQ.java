package tn.sfax.jms;

import org.apache.activemq.broker.BrokerService;

public class EmbeddedActiveMQ {

    public static void main(String[] args) {
        try {
            // Créer le broker
            BrokerService broker = new BrokerService();

            // Désactiver la persistance pour éviter KahaDB
            broker.setPersistent(false);

            // Démarrer le broker sur TCP port 61616
            broker.addConnector("tcp://0.0.0.0:61616");
            broker.start();

            System.out.println("Broker démarré sur tcp://localhost:61616");

            // Bloquer le thread principal pour garder le broker actif
            broker.waitUntilStopped();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
