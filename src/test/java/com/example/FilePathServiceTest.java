package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.File;

public class FilePathServiceTest {
    private final FilePathService service = new FilePathService();

    @Test
    public void testGetPath() {
        String folder = "users";
        String filename = "data.txt";
        
        // Mong doi duong dan su dung dau phan cach he thong hien tai
        String expected = folder + File.separator + filename;
        String actual = service.getPath(folder, filename);
        
        assertEquals(expected, actual, "Duong dan phai su dung dau phan cach cua he thong");
    }
}
