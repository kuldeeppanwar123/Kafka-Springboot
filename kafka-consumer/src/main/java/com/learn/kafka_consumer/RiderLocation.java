package com.learn.kafka_consumer;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class RiderLocation {
  private String riderId;
  private Double latitude;
  private Double longitude;
}
