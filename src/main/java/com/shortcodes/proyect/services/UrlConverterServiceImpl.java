package com.shortcodes.proyect.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shortcodes.proyect.entities.UrlConverter;
import com.shortcodes.proyect.repositories.UrlConverterRepository;

@Service
public class UrlConverterServiceImpl implements UrlConverterService {

    private static final Logger logger = LoggerFactory.getLogger(UrlConverterServiceImpl.class);

    @Autowired
    UrlConverterRepository UrlConverterRepository;

    @Override
    public UrlConverter saveUrl(String longURL) {
        
        UrlConverter urlConverterObject = new UrlConverter();
        urlConverterObject.setOriginalURL(longURL);
        urlConverterObject = UrlConverterRepository.save(urlConverterObject);

        String code = encodeBase62(urlConverterObject.getId());
        logger.info("Generated short code: {}", code);
        urlConverterObject.setShortURL(code);
        urlConverterObject.setOriginalURL(longURL);
        UrlConverterRepository.save(urlConverterObject);

        return urlConverterObject;

    }

    @Override
    public String getUrlFromShortUrl(String shortURL) {
        UrlConverter urlConverter = UrlConverterRepository.findFirstByShortURL(shortURL);
        String originalUrl = urlConverter.getOriginalURL();
        return originalUrl;
    }

    @Override
  public UrlConverter updateShortURL(String shortURL) {
        // Buscamos el objeto UrlConverter por su shortURL 
        UrlConverter urlConverter = UrlConverterRepository.findFirstByShortURL(shortURL);
        
        if(urlConverter != null) {
            UrlConverterRepository.delete(urlConverter);
            saveUrl(urlConverter.getOriginalURL());
        }

        return urlConverter;

  }



  private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

  private String encodeBase62(Long id) {
        StringBuilder sb = new StringBuilder();
        long num = id;
        if (num == 0) return "0";
        while (num > 0) {
            int remainder = (int) (num % 62);
            sb.append(BASE62.charAt(remainder));
            num /= 62;
        }
        // al revés porque vamos metiendo el último dígito primero
        return sb.reverse().toString();
    }

  @Override
  public void delete(String shortURL) {
    UrlConverter urlConverter = UrlConverterRepository.findFirstByShortURL(shortURL);
    if(urlConverter != null) {
        UrlConverterRepository.delete(urlConverter);
    }
        
  }

  


    


}
