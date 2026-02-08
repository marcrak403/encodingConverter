package com.rakit.encodingconverter;

import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@Service
public class EncodingConversionService {
    public static final Charset SOURCE_CHARSET = Charset.forName("ISO-8859-2");
    public static final Charset TARGET_CHARSET = StandardCharsets.UTF_8;
    
    public byte[] convertToUTF8(byte[] inputBytes) {
        if (inputBytes == null) throw new IllegalArgumentException("Input bytes cannot be null");
        if (inputBytes.length == 0) return new byte[0];
        
        CharBuffer decodedContent = SOURCE_CHARSET.decode(ByteBuffer.wrap(inputBytes));
        ByteBuffer encodedContent = TARGET_CHARSET.encode(decodedContent);
        
        byte[] outputBytes = new byte[encodedContent.remaining()];
        encodedContent.get(outputBytes);
        
        return outputBytes;
    }
}
