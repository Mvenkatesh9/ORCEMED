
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
import com.clinivapps.model.SiteCountReportModel;


public class SiteCountReportsView extends AbstractExcelView{
    SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<SiteCountReportModel>> reportMap = (Map<String, List<SiteCountReportModel>>)  model.get("SiteCountReport");
        final Map.Entry<String, List<SiteCountReportModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("v");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "SiteCountReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("S.No");
        excelHeader.createCell(1).setCellValue("Zone");
        excelHeader.createCell(2).setCellValue("Region");
        excelHeader.createCell(3).setCellValue("DR Name");
        excelHeader.createCell(4).setCellValue("Speciality");
        excelHeader.createCell(5).setCellValue("Site Unique Code");
        excelHeader.createCell(6).setCellValue("Site (Clinic/Hospital) Name");
        excelHeader.createCell(7).setCellValue("Site (Clinic/Hospital) Address");
        excelHeader.createCell(8).setCellValue("City");
        excelHeader.createCell(9).setCellValue("HQ");
        excelHeader.createCell(10).setCellValue("Area");
        excelHeader.createCell(11).setCellValue("State");
        excelHeader.createCell(12).setCellValue("Investigator Full Name");
        excelHeader.createCell(13).setCellValue("Investigator Qualification");
        excelHeader.createCell(14).setCellValue("Investigator Speciality");
        excelHeader.createCell(15).setCellValue("Investigator's Medical Registration Number");
        excelHeader.createCell(16).setCellValue("Investigator Mobile Number");
        excelHeader.createCell(17).setCellValue("Investigator Email Id");
        excelHeader.createCell(18).setCellValue("Date & Time on which Email & SMS Sent");
        excelHeader.createCell(19).setCellValue("Email Status");
        excelHeader.createCell(20).setCellValue("SMS Status");
        excelHeader.createCell(21).setCellValue("Remarks");
        excelHeader.createCell(22).setCellValue("No. of Patients Submitted");
        excelHeader.createCell(23).setCellValue("No. of Patients Approved");
 	
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<SiteCountReportModel> reportMap) {
        int rowNum = 1;
        for (SiteCountReportModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(rowNum-1);
            row.createCell(1).setCellValue(model.getZone());
            row.createCell(2).setCellValue(model.getRegion());
            row.createCell(3).setCellValue(model.getInvName());
            row.createCell(4).setCellValue(model.getInvSpeciality());
            row.createCell(5).setCellValue(model.getSiteCode());
            row.createCell(6).setCellValue(model.getSiteName());
            row.createCell(7).setCellValue(model.getAddress());
            row.createCell(8).setCellValue(model.getCity());
            row.createCell(9).setCellValue(model.getHq());
            row.createCell(10).setCellValue(model.getArea());
            row.createCell(11).setCellValue(model.getState());
            row.createCell(12).setCellValue(model.getInvName());
            row.createCell(13).setCellValue(model.getInvQualification());
            row.createCell(14).setCellValue(model.getInvSpeciality());
            row.createCell(15).setCellValue(model.getInvRegNumber());
            row.createCell(16).setCellValue(model.getInvMobile());
            row.createCell(17).setCellValue(model.getInvEmailId());
            row.createCell(18).setCellValue(model.getInvEmailDate());           
            row.createCell(19).setCellValue(model.getInvEmailStatus());     
            row.createCell(20).setCellValue(model.getInvMobileStatus());     
            row.createCell(21).setCellValue(model.getClinivRemarks());  
            row.createCell(22).setCellValue(model.getSubmittedPatientCount());  
            row.createCell(23).setCellValue(model.getApprovedPatientCount());  
        }
    }
}
