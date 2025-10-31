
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

public class ConsolidatedReportView extends AbstractExcelView {
	SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

	protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook,
			final HttpServletRequest request, final HttpServletResponse response) throws Exception {
		@SuppressWarnings("unchecked")
		Map<String, ConsolidatedReportModel> reportMap = (Map<String, ConsolidatedReportModel>) model
				.get("ConsolidatedReport");
		Map.Entry<String, ConsolidatedReportModel> entry = reportMap.entrySet().iterator().next();

		for (int i = 0; i < entry.getValue().getSections().size(); i++) {
			CRFSectionModelN sheet = entry.getValue().getSections().get(i);
			System.out.print("Title:"+ sheet.getTitle());
			String sheetTitle = sheet.getTitle().replaceAll("/", " ");
			 System.out.print("New:"+ sheetTitle);
			HSSFSheet excelSheet = workbook.createSheet(sheetTitle);
			this.setExcelHeader(excelSheet, sheet);
			workbook.setSheetName(i, sheetTitle);
			this.setExcelRows(excelSheet, sheet);
		}
	}

	public void setExcelHeader(HSSFSheet excelSheet, CRFSectionModelN reportMap) {
		HSSFRow excelHeader = excelSheet.createRow(0);
		excelHeader.createCell(0).setCellValue("Patient Id");
		System.out.print("ValueP" + reportMap.getPatientId());
		for (int i = 0; i < reportMap.getQuestions().size(); i++) {
			CRFQuestionModel question = reportMap.getQuestions().get(i);
			excelHeader.createCell(i+1).setCellValue(question.getTitle());
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, CRFSectionModelN reportMap) {
		HSSFRow row = excelSheet.createRow(1);
		row.createCell(0).setCellValue(reportMap.getPatientId());
		for (int i = 0; i < reportMap.getQuestions().size(); i++) {
			CRFQuestionModel question = reportMap.getQuestions().get(i);
			row.createCell(i+1).setCellValue(question.getAnswer());
		}
	}
}
