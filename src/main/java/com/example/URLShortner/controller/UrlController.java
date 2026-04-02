package com.example.URLShortner.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.URLShortner.service.UrlService;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Controller
public class UrlController {

    @Autowired
    private UrlService service;

    // ❗ REMOVE THIS if using static/index.html
    // @GetMapping("/")
    // public String home(){
    //     return "index";
    // }

    @PostMapping("/shorten")
    public String shorten(@RequestParam String originalUrl,
                          @RequestParam(required = false) String customAlias,
                          Model model){

        String code = service.shortenUrl(originalUrl, customAlias);

        // ✅ FIX: dynamic URL (no localhost)
        String shortUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/" + code)
                .toUriString();

        model.addAttribute("shortUrl", shortUrl);

        return "result";
    }

    @GetMapping("/{code:[a-zA-Z0-9]+}")
    public ResponseEntity<?> redirect(@PathVariable String code){
        String url = service.getOriginalUrl(code);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url))
                .build();
    }

    @GetMapping("/check-alias")
    public ResponseEntity<?> checkAlias(@RequestParam String alias){

        if(alias.length() < 3){
            return ResponseEntity.ok("too_short");
        }

        boolean exists = service.isAliasExists(alias);
        return ResponseEntity.ok(exists ? "taken" : "available");
    }
}