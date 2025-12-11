package utils;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;

import java.io.FileOutputStream;
import java.util.List;

public class ExcelUtils {

    public static void writeShoppingExcel(
            List<String> itemNames,
            List<Double> itemPrices,
            double calculatedTotal,
            double cartTotal) throws Exception {

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Shopping Summary");

        int rowNum = 0;

        // כותרות
        Row header = sheet.createRow(rowNum++);
        header.createCell(0).setCellValue("פריט");
        header.createCell(1).setCellValue("מחיר");

        // רשימת פריטים
        for (int i = 0; i < itemNames.size(); i++) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(itemNames.get(i));
            row.createCell(1).setCellValue(itemPrices.get(i));
        }

        // סכום מחושב
        Row calcRow = sheet.createRow(rowNum++);
        calcRow.createCell(0).setCellValue("סכום מחושב");
        calcRow.createCell(1).setCellValue(calculatedTotal);

        // סכום מהאתר
        Row cartRow = sheet.createRow(rowNum++);
        cartRow.createCell(0).setCellValue("סכום בעגלת קניות");
        cartRow.createCell(1).setCellValue(cartTotal);

        // בדיקת התאמה
        Row resultRow = sheet.createRow(rowNum++);
        resultRow.createCell(0).setCellValue("תוצאה");
        if (Math.abs(calculatedTotal - cartTotal) < 0.01) {
            resultRow.createCell(1).setCellValue("תקין – הסכומים תואמים ✔");
        } else {
            resultRow.createCell(1).setCellValue("שגוי – הסכומים לא תואמים ❌");
        }

        FileOutputStream fileOut = new FileOutputStream("shopping_summary.xlsx");
        workbook.write(fileOut);
        fileOut.close();
        workbook.close();

        System.out.println("Excel file generated: shopping_summary.xlsx");
    }
}
