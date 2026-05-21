// ExcelReader.java

package com.qentelli.FrameworkTest.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static String getCellData(
            String filePath,
            String sheetName,
            int rowNum,
            int colNum) {

        String data = "";

        try {

            FileInputStream fis =new FileInputStream(filePath);

            Workbook workbook =new XSSFWorkbook(fis);

            Sheet sheet =workbook.getSheet(sheetName);

            Row row =sheet.getRow(rowNum);

            Cell cell =row.getCell(colNum);

            data = cell.toString();

            workbook.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        return data;
    }
}