package Mentor.Lesson12;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.List;

public class ExcelTask {
    public static <T> void writeToExcel(List<T> data, String fileName) throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Sheet1");

        if (data == null || data.isEmpty()) {
            workbook.close();
            return;
        }

        Class<?> clazz = data.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();

        // HEADER ROW
        Row headerRow = sheet.createRow(0);

        for (int i = 0; i < fields.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(fields[i].getName());
        }

        // DATA ROWS
        for (int i = 0; i < data.size(); i++) {

            Row row = sheet.createRow(i + 1);
            T obj = data.get(i);

            for (int j = 0; j < fields.length; j++) {

                fields[j].setAccessible(true);
                Object value = fields[j].get(obj);

                Cell cell = row.createCell(j);

                if (value == null) {
                    cell.setCellValue("");
                } else if (value instanceof Number) {
                    cell.setCellValue(((Number) value).doubleValue());
                } else if (value instanceof Boolean) {
                    cell.setCellValue((Boolean) value);
                } else {
                    cell.setCellValue(value.toString());
                }
            }
        }

        // Auto-size columns
        for (int i = 0; i < fields.length; i++) {
            sheet.autoSizeColumn(i);
        }

        FileOutputStream fos = new FileOutputStream(fileName);
        workbook.write(fos);

        fos.close();
        workbook.close();

    }
    public static void readExcel(String fileName) throws Exception {

        FileInputStream fis = new FileInputStream(fileName);
        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {

            for (Cell cell : row) {

                switch (cell.getCellType()) {

                    case STRING:
                        System.out.print(cell.getStringCellValue() + " ");
                        break;

                    case NUMERIC:
                        System.out.print(cell.getNumericCellValue() + " ");
                        break;

                    case BOOLEAN:
                        System.out.print(cell.getBooleanCellValue() + " ");
                        break;

                    default:
                        System.out.print(" ");
                }
            }

            System.out.println();
        }

        workbook.close();
        fis.close();

    }
}
