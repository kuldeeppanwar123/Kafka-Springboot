package com.learn.kafka_consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

  @KafkaListener(topics = "my-topic", groupId = "my-group")
  public void listen(String message){
    System.out.println("Received Message in listener: " + message);
  }

  @KafkaListener(topics = "my-topic", groupId = "my-group")
  public void listen2(String message){
    System.out.println("Received Message in listener 2: " + message);
  }

  @KafkaListener(topics = "my-topic-new", groupId = "my-rider-group")
  public void listen3(RiderLocation message){
    System.out.println("Received Message in listener 2: " + message);
  }
}
