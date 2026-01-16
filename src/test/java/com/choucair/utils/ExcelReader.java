package com.choucair.utils;



import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    public static String readCell(String file, String sheet, int row, int col) {
        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet s = workbook.getSheet(sheet);
            Row r = s.getRow(row);
            Cell c = r.getCell(col);

            return c.getStringCellValue();

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo Excel: " + e.getMessage(), e);
        }
    }
}


