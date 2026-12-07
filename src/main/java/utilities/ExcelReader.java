package utilities;

import commons.GlobalConstants;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Đọc dữ liệu test từ file Excel theo tên cột. Dòng 0 là tiêu đề cột, dữ liệu bắt đầu từ dòng 1.
 * Gọi {@link #switchToSheet(String)} trước khi đọc.
 */
public class ExcelReader {
    private static final String TEST_DATA_EXCEL_PATH = GlobalConstants.RELATIVE_PROJECT_PATH + File.separator
            + String.join(File.separator, "src", "main", "java", "utilities", "datadriventesting", "testData.xlsx");

    private final Map<String, Integer> columns = new HashMap<>();
    private Sheet currentSheet;

    /**
     * Mở file ở chế độ chỉ đọc (readOnly = true): nếu mở bình thường, POI ghi đè lại file khi đóng workbook.
     */
    public void switchToSheet(String sheetName) {
        columns.clear();
        try (Workbook workbook = WorkbookFactory.create(new File(TEST_DATA_EXCEL_PATH), null, true)) {
            currentSheet = workbook.getSheet(sheetName);
            if (currentSheet == null) {
                throw new IllegalArgumentException("Sheet '" + sheetName + "' not found in " + TEST_DATA_EXCEL_PATH);
            }
            currentSheet.getRow(0).forEach(cell -> columns.put(cell.getStringCellValue(), cell.getColumnIndex()));
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + TEST_DATA_EXCEL_PATH, e);
        }
    }

    /**
     * Số dòng dữ liệu của sheet hiện tại (không tính dòng tiêu đề).
     */
    public int getDataRowCount() {
        return currentSheet.getLastRowNum();
    }

    public String getCellData(String columnName, int rowIndex) {
        Integer columnIndex = columns.get(columnName);
        if (columnIndex == null) {
            throw new IllegalArgumentException("Column '" + columnName + "' not found");
        }
        Row row = currentSheet.getRow(rowIndex);
        return getCellDataAsString(row.getCell(columnIndex));
    }

    private String getCellDataAsString(Cell cell) {
        if (cell == null) {
            return "";
        }
        return switch (cell.getCellType()) {
            case STRING, FORMULA -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf((int) cell.getNumericCellValue());
            default -> "";
        };
    }
}
