package com.sumedh.urlshortner.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.sumedh.urlshortner.helper.ShortCodeGenerator;
import com.sumedh.urlshortner.repository.UrlRepository;

class UrlServiceTest {


    @Mock
    private UrlRepository urlRepository;

    @Mock
    private ShortCodeGenerator shortCodeGenerator;

    @InjectMocks
    private UrlService urlService;

    
	@Test
	void test() {
		//https://example.com
	}

}
