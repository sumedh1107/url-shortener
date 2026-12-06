package com.sumedh.urlshortner.helper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ShortCodeGeneratorTest {

	private final ShortCodeGenerator generator =
            new ShortCodeGenerator();

	String shortCode = generator.shortCodeGenerator(7);
	
	@Test
	void shouldGenerateSevenCharacterShortCode() {

		String shortCode = generator.shortCodeGenerator(7);
		assertEquals(7, shortCode.length());
	}
	
	@Test
	void alphaNumericMatchesInGeneratedShortCode() {

		String shortCode = generator.shortCodeGenerator(7);
		assertTrue(shortCode.matches("[A-Za-z0-9]{7}"));
	}
	
	 @Test
	    void shouldThrowExceptionForNegativeLength() {
		 assertThrows(
				 NegativeArraySizeException.class,
				    () -> generator.shortCodeGenerator(-1)
				);
	    }
	 
	 @Test
	    void shouldReturnEmptyStringForZeroLength() {

			String shortCode = generator.shortCodeGenerator(0);
			assertEquals(0,shortCode.length());
	    }
	

}
