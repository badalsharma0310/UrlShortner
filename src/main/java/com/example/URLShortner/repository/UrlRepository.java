package com.example.URLShortner.repository;

import com.example.URLShortner.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<UrlMapping, Long> {

    Optional<UrlMapping> findByShortCode(String shortCode);


    Optional<UrlMapping> findByCustomAlias(String customAlias);
}
