package com.fullstack.service;

import com.fullstack.model.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProducerService {

    private final KafkaTemplate kafkaTemplate;

    @Value("${kafka.topic.name}")
    private String topicName;

    public void sendMessage(String msg) {

        kafkaTemplate.send(topicName, msg);
    }

    public void sendEmpInfo(Employee employee) {

        kafkaTemplate.send(topicName, employee);
    }
}
