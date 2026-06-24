package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequestDto;
import com.bajaj.bfhl.dto.BfhlResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class BfhlServiceTest {

    @Autowired
    private BfhlService bfhlService;

    @Test
    public void testExampleA() {
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("bhumi_singh_24062026", response.getUserId());
        assertEquals("bhumi.singh@college.edu", response.getEmail());
        assertEquals("CHITKARA1234", response.getRollNumber());
        assertEquals(Arrays.asList("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    public void testExampleB() {
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("5"), response.getOddNumbers());
        assertEquals(Arrays.asList("2", "4", "92"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "Y", "B"), response.getAlphabets());
        assertEquals(Arrays.asList("&", "-", "*"), response.getSpecialCharacters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcatString());
    }

    @Test
    public void testExampleC() {
        BfhlRequestDto request = new BfhlRequestDto(Arrays.asList("A", "ABCD", "DOE"));
        BfhlResponseDto response = bfhlService.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcatString());
    }
}
