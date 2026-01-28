package edu.arun.VCCAssignment.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class VCCApp1Service {
    private final RestTemplate restTemplate = new RestTemplate();

    public String getNameFromService2() {
        String url = "http://192.168.29.253:8080/returnName";
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (RestClientException e) {
            System.out.println("Exception: " + e.getMessage());
            return null;
        }
    }
}
