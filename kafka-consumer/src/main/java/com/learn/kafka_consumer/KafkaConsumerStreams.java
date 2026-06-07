package com.learn.kafka_consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class KafkaConsumerStreams {

  @Bean
  public Consumer<RiderLocation> consumeRiderLocation() {
    return riderLocation -> {
      System.out.println("Consuming: " + riderLocation.toString());
    };
  }

  @Bean
  public Consumer<String> consumeRiderStatus() {
    return riderStatus -> {
      System.out.println("Consuming: " + riderStatus);
    };
  }
}
