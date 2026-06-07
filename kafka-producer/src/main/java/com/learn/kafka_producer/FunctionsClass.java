package com.learn.kafka_producer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class FunctionsClass {

  @Bean
  public Function<String, String> upperCaseFunction() {
    return String::toUpperCase;
  }
}
