package com.sumedh.urlshortner.DTO;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


public class URLRequstDTO {
	
	@NotNull  @NotEmpty 
	 @Pattern(
		        regexp = "^https://([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}(/.*)?$",
		        message = "Must be a valid website URL starting with https://"
		    )
	private String originalUrl;

	public String getOriginalUrl() {
		return originalUrl;
	}

	public void setOriginalUrl(String originalUrl) {
		this.originalUrl = originalUrl;
	}
}
