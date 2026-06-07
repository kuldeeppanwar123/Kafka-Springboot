package com.learn.kafka_producer;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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
