package com.example.datapipilineservice.service;

import com.example.datapipilineservice.model.Listing;
import com.example.datapipilineservice.scrapper.RealEstateScraper;
import com.example.datapipilineservice.utils.ScraperUtils;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ScraperService {

    private final RealEstateScraper scraper = new RealEstateScraper();

    public List<Listing> getAllListings() {
        List<Map<String, String>> rawListings = scraper.scrape();
        return rawListings.stream()
                .map(this::convertMapToListing)
                .collect(Collectors.toList());
    }

    private Listing convertMapToListing(Map<String, String> map) {
        Listing l = new Listing();
        l.setTitle(map.get("title"));
        l.setHref(map.get("href"));
        l.setArea(ScraperUtils.cleanArea(map.get("area")));
        l.setPrice(ScraperUtils.cleanPrice(map.get("price")));
        l.setRooms(map.get("rooms"));
        l.setDate(map.get("date"));
        l.setFloor(map.get("На кој спрат"));
        l.setBedrooms(map.get("Спални"));
        l.setBathrooms(map.get("Бањи"));
        l.setGarage(map.get("Гаража/Паркинг"));
        l.setBalcony(map.get("Балкони"));
        l.setCondition(map.get("Состојба"));
        l.setBuiltYear(map.get("Изграден"));
        l.setElevator(map.get("Лифт"));
        l.setOrientation(map.get("Ориентација"));
        l.setHeating(map.get("Греење"));
        l.setBasement(map.get("Подрум"));
        l.setLocation(map.get("Локација"));
        return l;
    }
}
