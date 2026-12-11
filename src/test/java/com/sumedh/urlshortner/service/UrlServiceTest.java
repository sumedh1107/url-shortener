package com.sumedh.urlshortner.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith; 
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sumedh.urlshortner.DTO.URLRequstDTO;
import com.sumedh.urlshortner.DTO.URLResponseDTO;
import com.sumedh.urlshortner.entity.URL;
import com.sumedh.urlshortner.exception.UrlNotFoundException;
import com.sumedh.urlshortner.helper.ShortCodeGenerator;
import com.sumedh.urlshortner.repository.UrlRepository;

@ExtendWith(MockitoExtension.class)
class UrlServiceTest {


    @Mock
    private UrlRepository urlRepository;

    @Mock
    private ShortCodeGenerator shortCodeGenerator;

    @InjectMocks
    private UrlService urlService;

    
	@Test
	void shouldReturnOriginalUrlWhenShortCodeExists() {
		//https://example.com
		//create an URL
		URL url = new URL();
		url.setOriginalUrl("https://example.com");
		
		Mockito.when(urlRepository.findByShortCode("abc1234"))
					.thenReturn(Optional.of(url));
		
		String actual = urlService.getOriginalUrl("abc1234");
		
		assertEquals("https://example.com", actual);
	}
	
	@Test
	void shouldThrowExceptionWhenShortCodeDoesNotExist() {
		
	    // Arrange
	    Mockito.when(urlRepository.findByShortCode("non_existing_short_code_value"))
	           .thenReturn(Optional.empty());

	    // Act & Assert
	    assertThrows(
	        UrlNotFoundException.class,
	        () -> urlService.getOriginalUrl("non_existing_short_code_value")
	    );
	    /*
	       try {
        urlService.getOriginalUrl("miss123");
        fail("Expected UrlNotFoundException was not thrown");
    } catch (UrlNotFoundException e) {
        // Expected exception
    } */
	}
	
	@Test
	void shouldSaveUrlWithNewShortCode() {

	    // Arrange
	    URLRequstDTO request = new URLRequstDTO();
	    request.setOriginalUrl("https://example.com");

	    Mockito.when(shortCodeGenerator.shortCodeGenerator(7))
	           .thenReturn("abc1234");

	    Mockito.when(urlRepository.existsByShortCode("abc1234"))
	           .thenReturn(false);

	    Mockito.when(urlRepository.save(Mockito.any(URL.class)))
	           .thenAnswer(invocation -> invocation.getArgument(0));

	    // Act
	    URLResponseDTO response =
	            urlService.saveURLWithShortCode(request);

	    // Assert
	    assertEquals("https://example.com", response.getOriginalUrl());
	    assertEquals("abc1234", response.getShortCode());

	    Mockito.verify(urlRepository).save(Mockito.any(URL.class));
	     
	}
	
	@Test
	void testShortCodeGenerationCollisionLogic() {
		//when wee get exisitng short code the we will attempt to generate new
		URLRequstDTO request = new URLRequstDTO();
	    request.setOriginalUrl("https://example.com");
	    
		Mockito.when(shortCodeGenerator.shortCodeGenerator(7))
	       .thenReturn("abc1234", "xyz9876"); 
		
		Mockito.when(urlRepository.existsByShortCode("abc1234"))
	       .thenReturn(true);

		Mockito.when(urlRepository.existsByShortCode("xyz9876"))
		       .thenReturn(false);
		
		 Mockito.when(urlRepository.save(Mockito.any(URL.class)))
         .thenAnswer(invocation -> invocation.getArgument(0));
		// Act
	    URLResponseDTO response =
	            urlService.saveURLWithShortCode(request);
	    
		 assertEquals("xyz9876", response.getShortCode());
		 
		 Mockito.verify(urlRepository).existsByShortCode("abc1234");

		 Mockito.verify(urlRepository).existsByShortCode("xyz9876");

		 Mockito.verify(urlRepository).save(Mockito.any(URL.class));
	}
	
	@Test
	void shouldThrowExceptionWhenUniqueShortCodeCannotBeGenerated() {

	    URLRequstDTO request = new URLRequstDTO();
	    request.setOriginalUrl("https://example.com");

	    // Generator always returns the same code
	    Mockito.when(shortCodeGenerator.shortCodeGenerator(7))
	           .thenReturn("abc1234");

	    // Every generated code already exists
	    Mockito.when(urlRepository.existsByShortCode(Mockito.anyString()))
	           .thenReturn(true);
  
	    assertThrows(
	    	    IllegalStateException.class,
	    	    () -> urlService.saveURLWithShortCode(request)
	    	);
	}
	
	@Test
	void shouldThrowExceptionWhenUrlIdDoesNotExist() {

	    // Arrange
	    Mockito.when(urlRepository.findById(999))
	           .thenReturn(Optional.empty());

	    // Act & Assert
	    UrlNotFoundException exception = assertThrows(
	        UrlNotFoundException.class,
	        () -> urlService.getURLByID(999)
	    );

	    assertEquals(
	        "URL with ID = 999 does not found",
	        exception.getMessage()
	    );
	}
	
	@Test
	void shouldReturnUrlWhenIdExists() {
	    // Arrange
	    URL url = new URL();
	    url.setOriginalUrl("https://www.google.com");
	    url.setShortCode("abc1234");

	    when(urlRepository.findById(1)).thenReturn(Optional.of(url));

	    // Act
	    URLResponseDTO response = urlService.getURLByID(1);

	    // Assert
	    assertNotNull(response);
	    assertEquals("https://www.google.com", response.getOriginalUrl());
	    assertEquals("abc1234", response.getShortCode());

	    verify(urlRepository, times(1)).findById(1);
	}
}
