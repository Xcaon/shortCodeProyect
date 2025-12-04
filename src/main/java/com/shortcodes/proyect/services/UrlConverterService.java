package com.shortcodes.proyect.services;

import com.shortcodes.proyect.entities.UrlConverter;

public interface UrlConverterService {
    
    UrlConverter saveUrl(String longURL);

    String getUrlFromShortUrl(String shortURL);

    UrlConverter updateShortURL(String shortURL);

    void delete(String shortURL);

}
