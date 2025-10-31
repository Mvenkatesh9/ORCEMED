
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
import com.clinivapps.model.InvestigationsReportModel;


public class InvestigationsReportView extends AbstractExcelView{
    SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<InvestigationsReportModel>> reportMap = (Map<String, List<InvestigationsReportModel>>)  model.get("InvestigationsReport");
        final Map.Entry<String, List<InvestigationsReportModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("v");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "InvestigationsReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("Patient Id");
        excelHeader.createCell(1).setCellValue("Serial Number");
        excelHeader.createCell(2).setCellValue("LDL-C");
        excelHeader.createCell(3).setCellValue("HbA1c");
        excelHeader.createCell(4).setCellValue("Urine Albumin");
        excelHeader.createCell(5).setCellValue("hsCRP");
        excelHeader.createCell(6).setCellValue("TG");
        excelHeader.createCell(7).setCellValue("Serum Creatinine");
        excelHeader.createCell(8).setCellValue("Total Cholesterol");
        excelHeader.createCell(9).setCellValue("HDL-C");
        excelHeader.createCell(10).setCellValue("VLDL");
        excelHeader.createCell(11).setCellValue("Fasting BG");
        excelHeader.createCell(12).setCellValue("PPBG");
        excelHeader.createCell(13).setCellValue("CT angiography");    	
        excelHeader.createCell(14).setCellValue("CAC");    	
      
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<InvestigationsReportModel> reportMap) {
        int rowNum = 1;
        for (final InvestigationsReportModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(model.getPatientId());
            row.createCell(1).setCellValue(model.getPatientNumber());
            row.createCell(2).setCellValue(model.getlDLC());
            row.createCell(3).setCellValue(model.getHba1c());
            row.createCell(4).setCellValue(model.getUrineAlbumin());
            row.createCell(5).setCellValue(model.getHsCRP());
            row.createCell(6).setCellValue(model.getTg());
            row.createCell(7).setCellValue(model.getSerumCreatinine());
            row.createCell(8).setCellValue(model.getTotalCholesterol());
            row.createCell(9).setCellValue(model.gethDLC());
            row.createCell(10).setCellValue(model.getVldl());
            row.createCell(11).setCellValue(model.getFastingBg());
            row.createCell(12).setCellValue(model.getpPBG());
            row.createCell(13).setCellValue(model.getcTAngiography());
            row.createCell(14).setCellValue(model.getcAC());

        }
    }
}
