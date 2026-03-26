package com.example.URLShortner.service;

import com.example.URLShortner.codeGenerator.Base62Encoder;
import com.example.URLShortner.model.UrlMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.URLShortner.repository.UrlRepository;


@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;


    public String shortenUrl(String originalUrl, String customAlias){
        UrlMapping mapping=new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        //Alias provided
        if(customAlias!=null && !customAlias.isEmpty()){

            mapping.setCustomAlias(customAlias);
            repository.save(mapping);
            return customAlias;
        }

        //Alias not provided
        repository.save(mapping);

        String shortcode=Base62Encoder.encode(mapping.getId());

        mapping.setShortCode(shortcode);

        repository.save(mapping);
        return shortcode;
    }


    public String getOriginalUrl(String code){
      UrlMapping mapping= repository.findByShortCode(code).orElse(null);

       if(mapping==null){
           mapping=repository.findByCustomAlias(code).orElse(null);
       }
       if(mapping==null){
           throw new RuntimeException("URL not found");
       }
       mapping.setClickCount(mapping.getClickCount()+1);
       repository.save(mapping);
       return mapping.getOriginalUrl();
    }

}
