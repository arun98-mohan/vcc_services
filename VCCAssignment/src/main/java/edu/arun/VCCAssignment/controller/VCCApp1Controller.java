package edu.arun.VCCAssignment.controller;

import edu.arun.VCCAssignment.service.VCCApp1Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VCCApp1Controller {

    @Autowired
    VCCApp1Service service;

    @GetMapping("/getNameFromService2")
    public String getNameFromService2(){
        System.out.println("In Service 1 Controller");
        return service.getNameFromService2();
    }

}
