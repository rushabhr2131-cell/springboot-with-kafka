package com.fullstack.controller;

import com.fullstack.model.Employee;
import com.fullstack.service.ProducerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producers")
@RequiredArgsConstructor
@Slf4j
public class ProducerController {

    private final ProducerService producerService;

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody String msg) {
        producerService.sendMessage(msg);

        return new ResponseEntity<>("Please check msg in Consumers Service Logs and Check in Offset Explorer", HttpStatus.OK);
    }

    @PostMapping("/sendempinfo")
    public ResponseEntity<String> sendEmpInfo(@RequestBody Employee employee) {

        producerService.sendEmpInfo(employee);

        return new ResponseEntity<>("Please Check Employee Data in Consumer Service Logs & check in Offset Explorer also", HttpStatus.OK);
    }
}
