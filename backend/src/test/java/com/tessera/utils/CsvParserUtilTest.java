package com.tessera.utils;

import com.tessera.dto.CsvPreviewResponse;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class CsvParserUtilTest {

    @Test
    void parsePreview_ValidCsv_ReturnsPreview() throws IOException {
        String csvContent = "transaction_reference,sender_account_id,receiver_account_id,amount,tx_timestamp\n" +
                "TX1001,5001,6001,150.50,2023-10-01T10:15:30\n" +
                "TX1002,5002,6002,2000.00,2023-10-01T11:20:45\n";

        MockMultipartFile mockFile = new MockMultipartFile(
                "file",
                "test.csv",
                "text/csv",
                csvContent.getBytes()
        );

        String batchId = "batch-123";

        CsvPreviewResponse response = CsvParserUtil.parsePreview(mockFile, batchId);

        assertNotNull(response);
        assertEquals(batchId, response.getBatchId());
        assertEquals(5, response.getColumns().size());
        assertEquals("transaction_reference", response.getColumns().get(0));
        assertEquals(2, response.getPreviewRows().size());
        assertEquals("TX1001", response.getPreviewRows().get(0).get("transaction_reference"));
        assertEquals("150.50", response.getPreviewRows().get(0).get("amount"));
    }

    @Test
    void parsePreview_EmptyCsv_ThrowsException() {
        MockMultipartFile mockFile = new MockMultipartFile(
                "file",
                "empty.csv",
                "text/csv",
                "".getBytes()
        );

        assertThrows(IllegalArgumentException.class, () -> {
            CsvParserUtil.parsePreview(mockFile, "batch-123");
        });
    }
}
