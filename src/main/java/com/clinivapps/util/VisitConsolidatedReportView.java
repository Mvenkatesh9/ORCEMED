
package com.clinivapps.util;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import java.util.Map;

import org.springframework.web.servlet.view.document.AbstractExcelView;

import com.clinivapps.model.CRFQuestionModel;
import com.clinivapps.model.CRFSectionModelN;
import com.clinivapps.model.ConsolidatedReportModel;

public class VisitConsolidatedReportView extends AbstractExcelView {
	SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

	protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook,
			final HttpServletRequest request, final HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		Map<String, ConsolidatedReportModel> reportMap = (Map<String, ConsolidatedReportModel>) model
				.get("ConsolidatedReportV");
		Map.Entry<String, ConsolidatedReportModel> entry = reportMap.entrySet().iterator().next();

		for (int i = 0; i < entry.getValue().getSections().size(); i++) {
			CRFSectionModelN sheet = entry.getValue().getSections().get(i);
//			System.out.print("Title:" + sheet.getTitle());
			String sheetTitle = sheet.getTitle().replaceAll("/", " ");
//			System.out.print("New:" + sheetTitle);
			HSSFSheet excelSheet = workbook.createSheet(sheetTitle);
			this.setExcelHeader(excelSheet, sheet);
			workbook.setSheetName(i, sheetTitle);
		}
	}

	public void setExcelHeader(HSSFSheet excelSheet, CRFSectionModelN reportMap) {
		HSSFRow excelHeader = excelSheet.createRow(0);
		excelHeader.createCell(0).setCellValue("System Patient Id");
		excelHeader.createCell(1).setCellValue("Patient Initials");
		excelHeader.createCell(2).setCellValue("Screening Number");
		excelHeader.createCell(3).setCellValue("Randomization Number");
		excelHeader.createCell(4).setCellValue("Visit Name");
		if (reportMap.getQuestions() != null) {
			for (int i = 0; i < reportMap.getQuestions().size(); i++) {
				CRFQuestionModel question = reportMap.getQuestions().get(i);
				excelHeader.createCell(i + 5).setCellValue(question.getTitle());
				this.setExcelRows(excelSheet, question, i+5);
			}
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, CRFQuestionModel reportMap, int position) {
		if (reportMap.getAnswers() != null) {
			System.out.print("Quest" + reportMap.getTitle() + position);
			for (int i = 0; i < reportMap.getAnswers().size(); i++) {
				HSSFRow row = null;
				CRFQuestionModel question = reportMap.getAnswers().get(i);
				if (position == 5) {
					row = excelSheet.createRow(i + 1);
					row.createCell(0).setCellValue(question.getPatientId());
					row.createCell(1).setCellValue(question.getPatientName());
					row.createCell(2).setCellValue(question.getScrNumber());
					row.createCell(3).setCellValue(question.getRandomNumber());
					row.createCell(4).setCellValue(question.getVisitName());
					row.createCell(position).setCellValue(question.getAnswer());
				}
				else {
					row = excelSheet.getRow(i + 1);
					row.createCell(position).setCellValue(question.getAnswer());
				}
			}
		}
	}
}
