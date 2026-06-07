package com.learn.kafka_producer;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class KafkaProducer {
  private final KafkaTemplate<String, Object> kafkaTemplate;

  @PostMapping("/send")
  public String sendMessage(@RequestParam String message) {
    kafkaTemplate.send("my-topic-new", message);
    return "message sent successfully";
  }


  @PostMapping("/rider/send")
  public String sendRiderMessage(@RequestBody RiderLocation riderLocation) {
    kafkaTemplate.send("my-topic-new", riderLocation);
    return "Rider message sent successfully";
  }
}
