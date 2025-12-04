package com.shortcodes.proyect.controllers;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shortcodes.proyect.entities.UrlConverter;
import com.shortcodes.proyect.services.UrlConverterService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api/converter")
public class urlConverterController {
    
    @Autowired
    UrlConverterService urlConverterService;

    @PostMapping("/create")
    public ResponseEntity<?> createShortUrl(@RequestBody UrlConverter urlConverter){
        return ResponseEntity.status(HttpStatus.CREATED).body(urlConverterService.saveUrl(urlConverter.getOriginalURL()));
    }

    @GetMapping("/search")
    public ResponseEntity<?> getUrlFromShortUrl(@RequestBody UrlConverter urlConverter){
        return ResponseEntity.status(HttpStatus.OK).body(urlConverterService.getUrlFromShortUrl(urlConverter.getShortURL()));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateFromShortUrl(@RequestBody UrlConverter urlConverter){
        return ResponseEntity.status(HttpStatus.OK).body(urlConverterService.updateShortURL(urlConverter.getShortURL()));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteFromShortUrl(@RequestBody UrlConverter urlConverter){
        urlConverterService.delete(urlConverter.getShortURL());
        return ResponseEntity.status(HttpStatus.OK).body("Deleted successfully");
    }

}
