package com.example.datapipilineservice;

import com.example.datapipilineservice.scrapper.RealEstateScraper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;
import java.util.Map;

@SpringBootApplication
@EnableScheduling
public class DataPipilineServiceApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DataPipilineServiceApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Starting Data Pipeline...");

		// 1️⃣ Scrape
		RealEstateScraper scraper = new RealEstateScraper();
		List<Map<String, String>> rawListings = scraper.scrape();
		System.out.println("Scraped " + rawListings.size() + " listings.");

		// 2️⃣ Print first 10 full listings
		System.out.println("First 10 listings:");
		for (int i = 0; i < Math.min(10, rawListings.size()); i++) {
			System.out.println(rawListings.get(i));
		}

		System.out.println("Data Pipeline finished.");
	}
}
