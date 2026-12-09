package com.sumedh.urlshortner.controller;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import com.sumedh.urlshortner.DTO.URLRequstDTO;
import com.sumedh.urlshortner.DTO.URLResponseDTO;
import com.sumedh.urlshortner.entity.URL;
import com.sumedh.urlshortner.exception.UrlNotFoundException;
import com.sumedh.urlshortner.service.UrlService;

@WebMvcTest(UrlController.class)
public class UrlControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@MockitoBean
	private UrlService urlService;
	
	@Test
	public void returnBadErrorOnEmptyURL() throws Exception{
		
	    String requestBody = """
	            {
	                "originalUrl": ""
	            }
	            """;

	    mockMvc.perform(post("/api/v1/saveurlwithshortcode")
	                    .contentType(MediaType.APPLICATION_JSON)
	                    .content(requestBody))

	            .andExpect(status().isBadRequest())
	            .andExpect(jsonPath("$.status").value(400))
	            .andExpect(jsonPath("$.path")
	                    .value("/api/v1/saveurlwithshortcode"));

	    verifyNoInteractions(urlService);
		
	}
	
	@Test
	void successfulURLCreation() throws Exception {
		URL savedUrl = new URL();
		savedUrl.setOriginalUrl("https://example.com");
		savedUrl.setShortCode("abc1234");
		String requestBody = """
		        {
		            "originalUrl": "https://example.com"
		        }
		        """;

		URLResponseDTO response = new URLResponseDTO(savedUrl);
		
		Mockito.when(urlService.saveURLWithShortCode(
		        Mockito.any(URLRequstDTO.class)))
		       .thenReturn(response);
		 
			mockMvc.perform(post("/api/v1/saveurlwithshortcode")
			        .contentType(MediaType.APPLICATION_JSON)
			        .content(requestBody)) 
					.andExpect(status().isOk())
					.andExpect(jsonPath("$.originalUrl")
					        .value("https://example.com"))
					.andExpect(jsonPath("$.shortCode")
					        .value("abc1234"));
			
			Mockito.verify(urlService, Mockito.times(1))
		       .saveURLWithShortCode(Mockito.any(URLRequstDTO.class));
	}
	
	@Test
	void getURLByID() throws Exception {
//		Arrange–Act–Assert pattern while writing tests
		URL url = new URL();
		url.setOriginalUrl("https://example.com");
		url.setShortCode("abc1234");

		URLResponseDTO response = new URLResponseDTO(url);
		//stubbing
		Mockito.when(urlService.getURLByID(1))
	       .thenReturn(response);
		
		mockMvc.perform(get("/api/v1/urls/id/1"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.originalUrl")
		        .value("https://example.com"))
		.andExpect(jsonPath("$.shortCode")
		        .value("abc1234"));
		
		Mockito.verify(urlService, Mockito.times(1))
	       .getURLByID(1);
	}
	
	@Test
	void UrlIdNotFound() throws Exception {
		
		Mockito.when(urlService.getURLByID(999))
	       .thenThrow(new UrlNotFoundException("URL not found"));
		
		mockMvc.perform(get("/api/v1/urls/id/999"))
	       .andExpect(status().isNotFound())
	       .andExpect(jsonPath("$.status").value(404))
	       .andExpect(jsonPath("$.message").value("URL not found"));;
	}
	
	@Test
	void successfulURLRedirect() throws Exception {
		//Stub the service
		Mockito.when(urlService.getOriginalUrl("abc1234"))
	       .thenReturn("https://example.com");
		//Perform the GET request
		mockMvc.perform(get("/api/v1/urls/abc1234"))
		.andExpect(status().isFound())
		.andExpect(header().string(
		        "Location", "https://example.com"
		));
		Mockito.verify(urlService, Mockito.times(1))
	       .getOriginalUrl("abc1234"); 
		
	}
	
	@Test
	void shouldReturn404WhenShortCodeDoesNotExist() throws Exception {

	    Mockito.when(urlService.getOriginalUrl("miss123"))
	           .thenThrow(new UrlNotFoundException("Short URL not found"));

	    mockMvc.perform(get("/api/v1/urls/miss123"))
	           .andExpect(status().isNotFound())
	           .andExpect(jsonPath("$.status").value(404))
	           .andExpect(jsonPath("$.message")
	                   .value("Short URL not found"));

	    Mockito.verify(urlService, Mockito.times(1))
	           .getOriginalUrl("miss123");
	}
	
	@Test
	void shouldReturnInternalServerError() throws Exception {

	    Mockito.when(urlService.getURLByID(500))
	           .thenThrow(new RuntimeException("Simulated failure"));

	    mockMvc.perform(get("/api/v1/urls/id/500"))
	           .andExpect(status().isInternalServerError())
	           .andExpect(jsonPath("$.status").value(500))
	           .andExpect(jsonPath("$.message")
	                   .value("An unexpected error occurred"));
	}
}
