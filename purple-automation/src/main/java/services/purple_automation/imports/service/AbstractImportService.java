package services.purple_automation.imports.service;

import org.apache.commons.csv.CSVRecord;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class AbstractImportService {

  public void validateFile(MultipartFile file) {

    if (file.isEmpty() || file == null) {
      throw new IllegalArgumentException("A file must be provided");
    }
    if (!file.getOriginalFilename().endsWith(".csv")) {
      throw new IllegalArgumentException("File must use .csv extension");
    }
    if (!file.getContentType().equalsIgnoreCase("text/csv")) {
      throw new RuntimeException("Unsupport file type");
    }

  }

  public void processFile(MultipartFile file) throws IOException {
    validateFile(file);

  }

  public void validateRow(CSVRecord row) {
    // do nothing
  }
}
