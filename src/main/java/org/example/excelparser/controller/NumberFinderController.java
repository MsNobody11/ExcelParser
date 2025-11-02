package org.example.excelparser.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.example.excelparser.dao.response.FindNumberResponse;
import org.example.excelparser.service.NumberFinderService;
import org.example.excelparser.util.ExcelUtils;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class NumberFinderController {

  private final NumberFinderService numberFinderService;

  @PostMapping(
      value = "/find-number",
      consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
      produces = MediaType.APPLICATION_JSON_VALUE
  )
  @Operation(
      summary = "Найти N-й наименьший элемент в Excel файле",
      description = "Метод принимает Excel-файл и число N, возвращает N-ное минимальное число из файла"
  )
  public ResponseEntity<FindNumberResponse> findNumber(
      @Parameter(description = "Excel файл с числами")
      @RequestPart("file") MultipartFile file,

      @Parameter(description = "Порядковый номер минимального числа (N >= 1)")
      @RequestParam("N") int n
  ){
    try {
      // Проверка типа файла
      if (!ExcelUtils.isExcelFile(file)) {
        return ResponseEntity.badRequest()
            .body(new FindNumberResponse(null, true,"Файл должен быть в формате Excel (.xlsx)"));
      }

      int result = numberFinderService.findNumber(file, n);
      return ResponseEntity.ok(new FindNumberResponse(result, false, null));
    } catch (Exception e) {
      return ResponseEntity.badRequest()
          .body(new FindNumberResponse(null, true, e.getMessage()));
    }
  }

}
