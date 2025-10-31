
package com.clinivapps.util;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletRequest;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import java.util.Map;
import org.springframework.web.servlet.view.document.AbstractExcelView;

import com.clinivapps.model.BasicDataReportModel;
import com.clinivapps.model.DemographicReportModel;


public class BasicDataReportsView extends AbstractExcelView{
    SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<BasicDataReportModel>> reportMap = (Map<String, List<BasicDataReportModel>>)  model.get("BasicDataReport");
        final Map.Entry<String, List<BasicDataReportModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("v");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "BasicDataReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("Registered Date");
        excelHeader.createCell(1).setCellValue("Patient Id");
        excelHeader.createCell(2).setCellValue("Patient Name");
        excelHeader.createCell(3).setCellValue("Patient Status");
        excelHeader.createCell(4).setCellValue("Site Name");
        excelHeader.createCell(5).setCellValue("Site Code");
        excelHeader.createCell(6).setCellValue("SD-Prescription");
        excelHeader.createCell(7).setCellValue("SD-Investigation");
 	
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<BasicDataReportModel> reportMap) {
        int rowNum = 1;
        for (BasicDataReportModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(dateTimeFormat.format(model.getRegDate()));
            row.createCell(1).setCellValue(model.getPatientId());
            row.createCell(2).setCellValue(model.getPatientName());
            row.createCell(3).setCellValue(model.getPatientStatus());
            row.createCell(4).setCellValue(model.getSiteName());
            row.createCell(5).setCellValue(model.getSiteCode());
            row.createCell(6).setCellValue(model.getPrescription());
            row.createCell(7).setCellValue(model.getInvestigation());
           
        }
    }
}
