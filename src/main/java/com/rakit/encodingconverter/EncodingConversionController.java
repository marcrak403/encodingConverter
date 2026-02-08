package com.rakit.encodingconverter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class EncodingConversionController {
    private static final Logger log = LoggerFactory.getLogger(EncodingConversionController.class);
    
    private final EncodingConversionService conversionService;
    
    public EncodingConversionController(EncodingConversionService converterService) {
        this.conversionService = converterService;
    }
    
    @PostMapping(value = "/convert", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ByteArrayResource> convertToUTF8(@RequestParam MultipartFile file) {
        if (file.isEmpty()) {
            log.warn("Uploaded file is empty");
            return ResponseEntity.badRequest().build();
        }
        
        try {
            byte[] convertedBytes = conversionService.convertToUTF8(file.getBytes());
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(convertedBytes.length)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getOriginalFilename() + "\"")
                    .body(new ByteArrayResource(convertedBytes));
        } catch (IOException e) {
            log.error("Failed to read uploaded file:", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
