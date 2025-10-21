package com.example.datapipilineservice.scheduler;

import com.example.datapipilineservice.model.dto.ListingDTO;
import com.example.datapipilineservice.scrapper.RealEstateScraper;
import com.example.datapipilineservice.service.BackendService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ScraperScheduler {

    private final RealEstateScraper scraper = new RealEstateScraper();
    private final BackendService backendService;

    public ScraperScheduler(BackendService backendService) {
        this.backendService = backendService;
    }

    // Run every day at 2:00 AM
    @Scheduled(cron = "0 0 2 * * ?")
    public void runScraper() {
        System.out.println("Scraper started...");

        List<Map<String, String>> listings = scraper.scrape();

        for (Map<String, String> listingMap : listings) {
            ListingDTO dto = new ListingDTO(listingMap);
            backendService.sendListing(dto);
        }

        System.out.println("Scraper finished. Total listings sent: " + listings.size());
    }
}
