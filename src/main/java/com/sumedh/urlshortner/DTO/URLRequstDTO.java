package com.sumedh.urlshortner.DTO;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


public class URLRequstDTO {
	
	@NotBlank(message = "Original URL cannot be blank")
	@Pattern(
	    regexp = "^https?://\\S+$",
	    message = "URL must start with http:// or https://"
	)
	private String originalUrl;

	public String getOriginalUrl() {
		return originalUrl;
	}

	public void setOriginalUrl(String originalUrl) {
		this.originalUrl = originalUrl;
	}
}
