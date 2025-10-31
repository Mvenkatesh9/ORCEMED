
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
import com.clinivapps.model.PatientCountReportModel;


public class PatientCountReportsView extends AbstractExcelView{
    SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<PatientCountReportModel>> reportMap = (Map<String, List<PatientCountReportModel>>)  model.get("PatientCountReport");
        final Map.Entry<String, List<PatientCountReportModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("v");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "PatientCountReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("Site Unique Code");
        excelHeader.createCell(1).setCellValue("DR Name");
        excelHeader.createCell(2).setCellValue("Site (Clinic/Hospital) Name");
        excelHeader.createCell(3).setCellValue("Submitted Count");
        excelHeader.createCell(4).setCellValue("Approved Count");
 	
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<PatientCountReportModel> reportMap) {
        int rowNum = 1;
        for (PatientCountReportModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(model.getSiteCode());
            row.createCell(1).setCellValue(model.getDoctorName());
            row.createCell(2).setCellValue(model.getSiteName());
            row.createCell(3).setCellValue(model.getSubmittedPatientCount());
            row.createCell(4).setCellValue(model.getApprovedPatientCount());           
        }
    }
}
