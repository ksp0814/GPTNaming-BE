package com.example.naming.dto;

import lombok.Data;

@Data
public class NamingRequest {
    private String description;
    private String type;
    private String language;
    private String namingConvention;
}
