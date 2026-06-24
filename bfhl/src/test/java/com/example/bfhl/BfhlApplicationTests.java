package com.example.bfhl;

import com.example.bfhl.dto.DataRequestDto;
import com.example.bfhl.dto.DataResponseDto;
import com.example.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BfhlApplicationTests {

	@Autowired
	private BfhlService bfhlService;

	@Test
	void contextLoads() {
	}

	@Test
	void testExampleCaseA() {
		DataRequestDto request = new DataRequestDto();
		request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

		DataResponseDto response = bfhlService.processData(request);

		assertTrue(response.isSuccess());
		assertEquals("339", response.getSum());
		assertEquals("Ra", response.getConcatString());
		assertEquals(Arrays.asList("1"), response.getOddNumbers());
		assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
		assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
		assertEquals(Arrays.asList("$"), response.getSpecialCharacters());
	}
}
