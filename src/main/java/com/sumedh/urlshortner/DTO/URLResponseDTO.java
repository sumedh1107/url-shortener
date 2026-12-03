package com.sumedh.urlshortner.DTO;

import com.sumedh.urlshortner.entity.URL;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class URLResponseDTO {

	private int id;
	
	@NotBlank(message = "Original URL cannot be empty")
	@Pattern(
	    regexp = "^https?://.+",
	    message = "URL must start with http:// or https://"
	)private String originalUrl;
	
	private String shortCode;
	public URLResponseDTO(URL url) {
		//this.url = url;
		this.id = url.getId();
		this.originalUrl = url.getOriginalUrl();
		this.shortCode = url.getShortCode();
		
	}
	 
	
	public String getShortCode() {
		return shortCode;
	}


	public int getId() {
		return id;
	}


	public String getOriginalUrl() {
		return originalUrl;
	}

}
