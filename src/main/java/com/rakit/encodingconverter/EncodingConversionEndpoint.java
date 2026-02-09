package com.rakit.encodingconverter;

import jakarta.xml.bind.JAXBElement;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

@Endpoint
public class EncodingConversionEndpoint {
    private static final String NAMESPACE_URI = "http://rakit.com/encodingconverter";
    private static final Logger log = Logger.getLogger(EncodingConversionEndpoint.class.getName());
    private final EncodingConversionService conversionService;
    
    public EncodingConversionEndpoint(EncodingConversionService conversionService) {
        this.conversionService = conversionService;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "convertRequest")
    @ResponsePayload
    public JAXBElement<FileType> convertFile(@RequestPayload JAXBElement<FileType> request) {
        
        ObjectFactory objectFactory = new ObjectFactory();
        
        FileType requestFile = request.getValue();
        String fileName = requestFile.getFileName();
        byte[] fileContent = requestFile.getFileContent();
        
        byte[] fileContentUtf8 = conversionService.convertToUTF8(fileContent);
        
        String contentString = new String(fileContentUtf8, StandardCharsets.UTF_8);
        if (contentString.trim().startsWith("<?xml")) {
            contentString = contentString.replaceAll("(?i)encoding\\s*=\\s*['\"]ISO-8859-2['\"]", "encoding=\"UTF-8\"");
            fileContentUtf8 = contentString.getBytes(StandardCharsets.UTF_8);
        }
        
        var responseFile = objectFactory.createFileType();
        responseFile.setFileName(fileName);
        responseFile.setFileContent(fileContentUtf8);
        
        return objectFactory.createConvertResponse(responseFile);
    }
}
