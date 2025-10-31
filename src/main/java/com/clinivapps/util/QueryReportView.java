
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
import com.clinivapps.model.QueryDownloadModel;

public class QueryReportView extends AbstractExcelView {
	SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<QueryDownloadModel>> reportMap = (Map<String, List<QueryDownloadModel>>)  model.get("QueryReport");
        final Map.Entry<String, List<QueryDownloadModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("Queries");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "QueryReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("Query Id");
        excelHeader.createCell(1).setCellValue("System Patient Id");
        excelHeader.createCell(2).setCellValue("Visit Name");
        excelHeader.createCell(3).setCellValue("Form Name");
        excelHeader.createCell(4).setCellValue("Field Name");
        excelHeader.createCell(5).setCellValue("Original Answer");
        excelHeader.createCell(6).setCellValue("Modified Answer");
        excelHeader.createCell(7).setCellValue("Comments");
        excelHeader.createCell(8).setCellValue("User Role");
        excelHeader.createCell(9).setCellValue("Status");
        excelHeader.createCell(10).setCellValue("Created Date");  	
       
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<QueryDownloadModel> reportMap) {
        int rowNum = 1;
        for (final QueryDownloadModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(model.getQueryId());
            row.createCell(1).setCellValue(model.getPatientId());
            row.createCell(2).setCellValue(model.getVisitName());
            row.createCell(3).setCellValue(model.getSectionName());
            row.createCell(4).setCellValue(model.getQuestionName());
            row.createCell(5).setCellValue(model.getOriginalAnswer());
            row.createCell(6).setCellValue(model.getModifiedAnswer());
            row.createCell(7).setCellValue(model.getComments());
            row.createCell(8).setCellValue(model.getUpdatedFrom());
            row.createCell(9).setCellValue(model.getStatus());
            row.createCell(10).setCellValue(model.getCreatedDate());
        }
    }
}
