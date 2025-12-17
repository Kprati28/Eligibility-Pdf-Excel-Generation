package com.el.app.report;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.stereotype.Component;

import com.el.app.entity.EligibilityEntity;

@Component
public class ExcelGenerator {

	public static void generateExcel(List<EligibilityEntity> ellist, HttpServletResponse response) {

		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFSheet sheet = workbook.createSheet("Eligiblity Report");

		HSSFRow row = sheet.createRow(0);
		row.createCell(0).setCellValue("eId");
		row.createCell(1).setCellValue("caseNum");
		row.createCell(2).setCellValue("planName");
		row.createCell(3).setCellValue("planStatus");
		row.createCell(4).setCellValue("holderName");
		row.createCell(5).setCellValue("benefitAmt");
		row.createCell(6).setCellValue("denialReason");
		row.createCell(7).setCellValue("startDate");
		row.createCell(8).setCellValue("endDate");
		row.createCell(9).setCellValue("holderSsn");

		int i = 1;

		for (EligibilityEntity e : ellist) {

			HSSFRow dataRow = sheet.createRow(i);

			dataRow.createCell(0).setCellValue(e.getEId());
			dataRow.createCell(1).setCellValue(e.getCaseNum());
			dataRow.createCell(2).setCellValue(e.getPlanName());
			dataRow.createCell(3).setCellValue(e.getPlanStatus());
			dataRow.createCell(4).setCellValue(e.getHolderName());
			dataRow.createCell(5).setCellValue(String.valueOf(e.getBenefitAmt()));
			dataRow.createCell(6).setCellValue(e.getDenialReason());
			dataRow.createCell(7).setCellValue(String.valueOf(e.getStartDate()));
			dataRow.createCell(8).setCellValue(String.valueOf(e.getEndDate()));
			dataRow.createCell(9).setCellValue(e.getHolderSsn());

			i++;
		}
		try {
			workbook.write(response.getOutputStream());
			workbook.close();
			workbook.close();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

	}

}
