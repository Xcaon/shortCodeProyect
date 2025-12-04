package com.shortcodes.proyect.repositories;

import org.springframework.data.repository.CrudRepository;

import com.shortcodes.proyect.entities.UrlConverter;

public interface UrlConverterRepository extends CrudRepository<UrlConverter, Long> {
    
    UrlConverter findFirstByShortURL(String shortURL);


}
