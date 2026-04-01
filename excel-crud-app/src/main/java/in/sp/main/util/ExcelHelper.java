package in.sp.main.util;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import in.sp.main.entity.Student;

public class ExcelHelper {

	public static List<Student> excelToStudents(InputStream is) {

		List<Student> list = new ArrayList<>();

		try (Workbook workbook = new XSSFWorkbook(is)) {
			Sheet sheet = workbook.getSheetAt(0);
			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue;
				Student s = new Student();
				s.setName(getCellValue(row, 1));
				s.setEmail(getCellValue(row, 2));
				s.setPhonenumber(getCellValue(row, 3));
				s.setCity(getCellValue(row, 4));
				s.setCountry(getCellValue(row, 5));
				s.setPincode(getCellValue(row, 6));
				s.setStreet(getCellValue(row, 7));
				list.add(s);
			}

		} catch (Exception e) {
			e.printStackTrace(); // ⭐ REAL ERROR
			throw new RuntimeException("Fail to parse Excel: " + e.getMessage());
		}

		return list;
	}

	// ✅ SAFE METHOD
	private static String getCellValue(Row row, int index) {

		try {
			if (row == null || row.getCell(index) == null) {
				return "";
			}

			Cell cell = row.getCell(index);

			switch (cell.getCellType()) {

			case STRING:
				return cell.getStringCellValue();

			case NUMERIC:
				return String.valueOf((long) cell.getNumericCellValue());

			case BOOLEAN:
				return String.valueOf(cell.getBooleanCellValue());

			default:
				return "";
			}
		} catch (Exception e) {
			return "";
		}
	}

	public static Workbook studentsToExcel(List<Student> list) {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Students");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Id");
		header.createCell(1).setCellValue("Name");
		header.createCell(2).setCellValue("Email");
		header.createCell(3).setCellValue("Phone");
		header.createCell(4).setCellValue("City");
		header.createCell(5).setCellValue("Country");
		header.createCell(6).setCellValue("Pincode");
		header.createCell(7).setCellValue("Street");
		int rowIdx = 1;
		for (Student s : list) {
			Row row = sheet.createRow(rowIdx++);
			row.createCell(0).setCellValue(s.getId());
			row.createCell(1).setCellValue(s.getName());
			row.createCell(2).setCellValue(s.getEmail());
			row.createCell(3).setCellValue(s.getPhonenumber());
			row.createCell(4).setCellValue(s.getCity());
			row.createCell(5).setCellValue(s.getCountry());
			row.createCell(6).setCellValue(s.getPincode());
			row.createCell(7).setCellValue(s.getStreet());
		}

		return workbook;
	}
}