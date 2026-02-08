package com.rakit.encodingconverter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@SpringBootTest
class EncodingConverterApplicationTests {
    
    @Test
    void contextLoads() {
    }
    
    @Test
    void shouldConvertPolishCharacters() {
        EncodingConversionService service = new EncodingConversionService();
        
        String polishText = "Zażółć gęślą jaźń";
        byte[] iso88592Bytes = polishText.getBytes(Charset.forName("ISO-8859-2"));
        
        byte[] utf8Bytes = service.convertToUTF8(iso88592Bytes);
        String result = new String(utf8Bytes, StandardCharsets.UTF_8);
        
        Assertions.assertEquals(polishText, result);
        
        // Weryfikacja długości - ważne dla wykrycia problemu z array()
        Assertions.assertTrue(utf8Bytes.length > iso88592Bytes.length,
                "UTF-8 bytes should be longer than ISO-8859-2 bytes");
    }
    
    @Test
    void shouldHandleEmptyInput() {
        EncodingConversionService service = new EncodingConversionService();
        byte[] result = service.convertToUTF8(new byte[0]);
        Assertions.assertEquals(0, result.length);
    }
    
    @Test
    void shouldThrowExceptionForNullInput() {
        EncodingConversionService service = new EncodingConversionService();
        Assertions.assertThrows(IllegalArgumentException.class, () -> service.convertToUTF8(null));
    }
    
}
