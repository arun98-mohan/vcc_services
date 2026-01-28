package edu.arun.VCCAssignmentService2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Service2Controller {
    @GetMapping("/returnName")
    public String returnName(){
        return "VCC Assignment By ARUN PRASAD MOHAN";
    }
}
