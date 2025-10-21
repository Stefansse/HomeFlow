package com.example.datapipilineservice.model.dto;

import java.util.Map;

public class ListingDTO {
    private Map<String, String> fields;

    public ListingDTO(Map<String, String> fields) {
        this.fields = fields;
    }

    public Map<String, String> getFields() {
        return fields;
    }

    public void setFields(Map<String, String> fields) {
        this.fields = fields;
    }
}