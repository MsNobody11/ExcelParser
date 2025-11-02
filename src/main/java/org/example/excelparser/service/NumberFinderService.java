package org.example.excelparser.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class NumberFinderService {

  public List<Integer> readNumbersFromExcel(MultipartFile file) throws IOException {
    List<Integer> numbers = new ArrayList<>();

    //Читаем Excel и записываем в лист
    try (InputStream inputStream = file.getInputStream();
        Workbook workbook = new XSSFWorkbook(inputStream)) {

      Sheet sheet = workbook.getSheetAt(0);

      for (Row row : sheet) {
        Cell cell = row.getCell(0);
        if (cell != null && cell.getCellType() == CellType.NUMERIC) {
          double value = cell.getNumericCellValue();
          numbers.add((int) value);
        }
      }
    }

    if (numbers.isEmpty()) {
      throw new IllegalArgumentException("Файл не содержит чисел в первом столбце");
    }

    return numbers;
  }

  //Ищем число и делаем проверки
  public int findNumber(MultipartFile file, int n) throws IOException {
    if (n < 1) {
      throw new IllegalArgumentException("N должно быть больше или равно 1");
    }

    List<Integer> numbers = readNumbersFromExcel(file);

    if (n > numbers.size()) {
      throw new IllegalArgumentException("N не может быть больше количества чисел в файле. В файле " + numbers.size() + " чисел.");
    }

    return findMinimum(numbers, n);
  }

  //Непосредственный поиск минимального n-ного
  private int findMinimum(List<Integer> numbers, int n) {
    int[] arr = numbers.stream().mapToInt(Integer::intValue).toArray();
    return quickSelect(arr, 0, arr.length - 1, n - 1);
  }

  //Используем алгоритм QuickSelect
  private int quickSelect(int[] arr, int left, int right, int k) {
    if (left == right) {
      return arr[left];
    }

    int pivotIndex = partition(arr, left, right);

    if (k == pivotIndex) {
      return arr[k];
    } else if (k < pivotIndex) {
      return quickSelect(arr, left, pivotIndex - 1, k);
    } else {
      return quickSelect(arr, pivotIndex + 1, right, k);
    }
  }

  private int partition(int[] arr, int left, int right) {
    int pivot = arr[right];
    int i = left;

    for (int j = left; j < right; j++) {
      if (arr[j] <= pivot) {
        swap(arr, i, j);
        i++;
      }
    }
    swap(arr, i, right);
    return i;
  }

  private void swap(int[] arr, int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
  }

}
