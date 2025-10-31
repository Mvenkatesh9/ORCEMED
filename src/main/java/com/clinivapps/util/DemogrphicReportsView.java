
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

import com.clinivapps.model.DemographicReportModel;


public class DemogrphicReportsView extends AbstractExcelView {
  
	SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<DemographicReportModel>> reportMap = (Map<String, List<DemographicReportModel>>)  model.get("DemographicReport");
        final Map.Entry<String, List<DemographicReportModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("v");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "DemographicReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("Patient Id");
        excelHeader.createCell(1).setCellValue("Registration Number");
        excelHeader.createCell(2).setCellValue("Gender");
        excelHeader.createCell(3).setCellValue("Age");
        excelHeader.createCell(4).setCellValue("City/Town");
        excelHeader.createCell(5).setCellValue("State");
        excelHeader.createCell(6).setCellValue("Weight");
        excelHeader.createCell(7).setCellValue("Height");
        excelHeader.createCell(8).setCellValue("BMI");
        excelHeader.createCell(9).setCellValue("Smoker");
        excelHeader.createCell(10).setCellValue("Alcohol");
        excelHeader.createCell(11).setCellValue("Pulse");
        excelHeader.createCell(12).setCellValue("Blood Pressure");
        excelHeader.createCell(13).setCellValue("Registered Date");    	
       
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<DemographicReportModel> reportMap) {
        int rowNum = 1;
        for (final DemographicReportModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(model.getPatientid());
            row.createCell(1).setCellValue(model.getSerialNumber());
            row.createCell(2).setCellValue(model.getGender());
            row.createCell(3).setCellValue(model.getAge());
            row.createCell(6).setCellValue(model.getWeight());
            row.createCell(7).setCellValue(model.getHeight());
            row.createCell(8).setCellValue(model.getBmi());
            row.createCell(9).setCellValue(model.getSmoker());
            row.createCell(10).setCellValue(model.getAlcohol());
            row.createCell(11).setCellValue(model.getPulse());
            row.createCell(12).setCellValue(model.getBloodPressure());
            row.createCell(13).setCellValue(dateTimeFormat.format(model.getRegisteredDate()));
        }
    }
}
