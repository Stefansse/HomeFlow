package com.example.datapipilineservice.utils;

public class ScraperUtils {

    public static int parseRooms(String roomsText) {
        switch (roomsText.toLowerCase()) {
            case "dvosoben": return 2;
            case "trosoben": return 3;
            case "cetirisoben": return 4;
            default: return 0;
        }
    }

    public static String cleanPrice(String priceText) {
        if (priceText == null) return null;
        return priceText.replaceAll("[^\\d]", "");
    }

    public static String cleanArea(String areaText) {
        if (areaText == null) return null;
        return areaText.replace("m²", "").trim();
    }
}
