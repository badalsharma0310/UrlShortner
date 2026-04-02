package com.example.URLShortner.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class UrlMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 2000)
    private String originalUrl;

    private String shortCode;
    @Column(unique = true)
    private String customAlias;

    private int clickCount;

}
