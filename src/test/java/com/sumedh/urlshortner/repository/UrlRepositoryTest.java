package com.sumedh.urlshortner.repository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.sumedh.urlshortner.entity.URL;

@DataJpaTest
public class UrlRepositoryTest {

	@Autowired
	private UrlRepository urlRepository;
	
	
	@Test
	void saveURLinDatabase() {
		URL url = new URL();
		url.setOriginalUrl("https://example.com");
		url.setShortCode("abc1234");
		
		 URL savedUrl = urlRepository.save(url);
		// Verify generated ID
	    assertNotNull(savedUrl.getId());
	    
	    // Retrieve by ID
        Optional<URL> retrievedUrl =
                urlRepository.findById(savedUrl.getId());
        assertTrue(retrievedUrl.isPresent());
        
        // Verify persisted data
        assertEquals("https://example.com",
                retrievedUrl.get().getOriginalUrl());
        assertEquals("abc1234",
                retrievedUrl.get().getShortCode());
	}
	
	@Test
	void findByShortCode() {
		URL url = new URL();
		url.setOriginalUrl("https://example.com");
		url.setShortCode("abc1234");
		
		URL savedUrl = urlRepository.save(url);
		Optional<URL> retrievedUrl =	urlRepository.findByShortCode("abc1234");
		
		  assertTrue(retrievedUrl.isPresent());

		    assertEquals(
		            "https://example.com",
		            retrievedUrl.get().getOriginalUrl()
		    );

		    assertEquals(
		            "abc1234",
		            retrievedUrl.get().getShortCode()
		    );
	}
	
	@Test
	void existsByShortCode() {
		URL url = new URL();
		url.setOriginalUrl("https://example.com");
		url.setShortCode("abc1234");
		
		urlRepository.save(url);
	    boolean exists = urlRepository.existsByShortCode("abc1234");

		assertTrue(exists);
	}
	
	@Test
	void shouldReturnFalseWhenShortCodeDoesNotExist() {

	    boolean exists = urlRepository.existsByShortCode("miss123");

	    assertFalse(exists);
	}
	
	
	
}
