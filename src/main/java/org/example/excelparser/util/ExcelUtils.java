package org.example.excelparser.util;

import lombok.experimental.UtilityClass;
import org.springframework.web.multipart.MultipartFile;

@UtilityClass
public class ExcelUtils {

  public boolean isExcelFile(MultipartFile file) {
    String contentType = file.getContentType();
    String originalFilename = file.getOriginalFilename();

    return (contentType != null && contentType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) ||
        (originalFilename != null && originalFilename.toLowerCase().endsWith(".xlsx"));
  }

}
