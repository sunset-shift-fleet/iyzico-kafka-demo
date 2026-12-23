package org.erhanmutlu.payment.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

// Kafka beans are defined in KafkaConfig; Boot 2.5 Kafka auto-config needs spring-kafka 2.7+
@SpringBootApplication(exclude = KafkaAutoConfiguration.class)
@ComponentScan
public class PaymentRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentRestApplication.class, args);
    }
}
