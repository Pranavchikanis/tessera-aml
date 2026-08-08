package com.tessera.utils;

import com.tessera.dto.CsvPreviewResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class CsvParserUtil {

    public static CsvPreviewResponse parsePreviewFromFile(File file, String batchId) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            return parse(reader, batchId);
        }
    }

    public static CsvPreviewResponse parsePreview(MultipartFile file, String batchId) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            return parse(reader, batchId);
        }
    }

    private static CsvPreviewResponse parse(BufferedReader reader, String batchId) throws IOException {
        String headerLine = reader.readLine();
            if (headerLine == null || headerLine.trim().isEmpty()) {
                throw new IllegalArgumentException("CSV file is empty or missing headers.");
            }

            // Simple split for preview (in production, use OpenCSV or Apache Commons CSV for complex quotes)
            List<String> headers = Arrays.asList(headerLine.split(","));
            
            List<Map<String, String>> previewRows = new ArrayList<>();
            String line;
            int count = 0;
            
            while ((line = reader.readLine()) != null && count < 5) {
                String[] values = line.split(",", -1);
                Map<String, String> rowMap = new LinkedHashMap<>();
                for (int i = 0; i < headers.size(); i++) {
                    String value = (i < values.length) ? values[i].trim() : "";
                    rowMap.put(headers.get(i).trim(), value);
                }
                previewRows.add(rowMap);
                count++;
            }

            return CsvPreviewResponse.builder()
                    .batchId(batchId)
                    .columns(headers)
                    .previewRows(previewRows)
                    .build();
    }
}
