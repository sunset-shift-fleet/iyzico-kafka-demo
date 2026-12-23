package org.erhanmutlu.payment.consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

// Kafka beans are defined in KafkaConsumerConfig; Boot 2.5 Kafka auto-config needs spring-kafka 2.7+
@SpringBootApplication(exclude = KafkaAutoConfiguration.class)
@ComponentScan
public class PaymentConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentConsumerApplication.class, args);
    }
}
