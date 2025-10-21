package com.example.datapipilineservice.transformer;

import java.util.*;

public class DataTransformer {

    /**
     * Transform structured listings (main + detail) into readable display strings
     */
    public List<String> transform(List<Map<String, String>> rawListings) {
        List<String> transformed = new ArrayList<>();

        for (Map<String, String> raw : rawListings) {
            if (raw == null || raw.isEmpty()) continue;

            StringBuilder sb = new StringBuilder();

            // Basic info
            if (raw.containsKey("title")) sb.append("Title: ").append(raw.get("title")).append(" | ");
            if (raw.containsKey("price")) sb.append("Price: ").append(raw.get("price")).append(" | ");
            if (raw.containsKey("area")) sb.append("Area: ").append(raw.get("area")).append(" | ");
            if (raw.containsKey("rooms")) sb.append("Rooms: ").append(raw.get("rooms")).append(" | ");
            if (raw.containsKey("href")) sb.append("Link: ").append(raw.get("href")).append(" | ");
            if (raw.containsKey("date")) sb.append("Date: ").append(raw.get("date")).append(" | ");

            // Add all other fields
            for (Map.Entry<String, String> entry : raw.entrySet()) {
                String key = entry.getKey();
                if (key.equals("title") || key.equals("price") || key.equals("area") || key.equals("rooms")
                        || key.equals("href") || key.equals("date")) continue;
                sb.append(key).append(": ").append(entry.getValue()).append(" | ");
            }

            transformed.add(sb.toString().trim());
        }

        return transformed;
    }
}
