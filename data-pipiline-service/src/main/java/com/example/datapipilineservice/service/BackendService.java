package com.example.datapipilineservice.service;


import com.example.datapipilineservice.model.dto.ListingDTO;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class BackendService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String backendUrl = "http://localhost:8080/api/listings";

    public void sendListing(ListingDTO listing) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<ListingDTO> request = new HttpEntity<>(listing, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(backendUrl, request, String.class);
            System.out.println("Sent listing: " + response.getStatusCode());
        } catch (Exception e) {
            System.out.println("Failed to send listing to backend: " + e.getMessage());
        }
    }
}
