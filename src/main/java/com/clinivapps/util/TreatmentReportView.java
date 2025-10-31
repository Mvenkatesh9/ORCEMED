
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

import com.clinivapps.model.TreatmentReportModel;


public class TreatmentReportView extends AbstractExcelView
{
    SimpleDateFormat dateTimeFormat  = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    protected void buildExcelDocument(final Map<String, Object> model, final HSSFWorkbook workbook, final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        @SuppressWarnings("unchecked")
		final Map<String, List<TreatmentReportModel>> reportMap = (Map<String, List<TreatmentReportModel>>)  model.get("TreatmentReport");
        final Map.Entry<String, List<TreatmentReportModel>> entry = reportMap.entrySet().iterator().next();
        final HSSFSheet excelSheet = workbook.createSheet("v");
        this.setExcelHeader(excelSheet);
        workbook.setSheetName(0, "TreatmentReport");
        this.setExcelRows(excelSheet, entry.getValue());
    }
    
    public void setExcelHeader(final HSSFSheet excelSheet) {
        final HSSFRow excelHeader = excelSheet.createRow(0);
        excelHeader.createCell(0).setCellValue("Patient Id");
        excelHeader.createCell(1).setCellValue("Patient Serial Number");
        excelHeader.createCell(2).setCellValue("Family History");    	
        excelHeader.createCell(3).setCellValue("Hypertension");
        excelHeader.createCell(4).setCellValue("If Yes, Current treatment details");
        excelHeader.createCell(5).setCellValue("Dyslipidemia");
        excelHeader.createCell(6).setCellValue("If Yes, Years since dyslipidemia diagnosis");
        excelHeader.createCell(7).setCellValue("If Yes, Current treatment details");
        excelHeader.createCell(8).setCellValue("Statin Therapy");
        excelHeader.createCell(9).setCellValue("If Yes, which statin is used");
        excelHeader.createCell(10).setCellValue("If Yes, Dose of Statin (mg)");
        excelHeader.createCell(11).setCellValue("Type 2 Diabetes Mellitus");
        excelHeader.createCell(12).setCellValue("Years since Diagnosis of Diabetes");
        excelHeader.createCell(13).setCellValue("Current Treatment Details");
        excelHeader.createCell(14).setCellValue("History of Coronary Artery Disease (CAD)");
        excelHeader.createCell(15).setCellValue("If Yes, History of Myocardial Infarction (MI)");
        excelHeader.createCell(16).setCellValue("If Yes Coronary Intervention Done");
        excelHeader.createCell(17).setCellValue("If yes, Type of Intervention");
        excelHeader.createCell(18).setCellValue("History of Stroke");    	
        excelHeader.createCell(19).setCellValue("If Yes, Type of Stroke");    	
        excelHeader.createCell(20).setCellValue("Anti-platelet Therapy");    	
        excelHeader.createCell(21).setCellValue("If Yes, which drug/drugs are used");    	
        excelHeader.createCell(22).setCellValue("History of Chronic Kidney Disease (CKD)");    	
        excelHeader.createCell(23).setCellValue("If Yes, Stage of CKD"); 
           	
    }
    
    public void setExcelRows(final HSSFSheet excelSheet, final List<TreatmentReportModel> reportMap) {
        int rowNum = 1;
        for (final TreatmentReportModel model : reportMap) {
            final HSSFRow row = excelSheet.createRow(rowNum++);
            row.createCell(0).setCellValue(model.getPatientId());
            row.createCell(1).setCellValue(model.getPatientNumber());
            row.createCell(2).setCellValue(model.getFamilyHistory());
            row.createCell(3).setCellValue(model.getHypertension());
            row.createCell(4).setCellValue(model.getHypertensionYes());
            row.createCell(5).setCellValue(model.getDyslipidemia());
            row.createCell(6).setCellValue(model.getDyslipidemiaYes());
            row.createCell(7).setCellValue(model.getDyslipidemiaTreatmentDetails());
            row.createCell(8).setCellValue(model.getDoseStatinTherapy());
            row.createCell(9).setCellValue(model.getDoseStatinTherapyYes());
            row.createCell(10).setCellValue(model.getDoseStatinTherapyValue());
            row.createCell(11).setCellValue(model.getConfirmedTypediabetes());
            row.createCell(12).setCellValue(model.getYearsDiagnosis());
            row.createCell(13).setCellValue(model.getCurrentTreatmentDetails());
            row.createCell(14).setCellValue(model.getHistoryofCoronaryArteryDisease());
            row.createCell(15).setCellValue(model.getHistoryofMI());
            row.createCell(16).setCellValue(model.getCoronaryInterventionDone());
            row.createCell(17).setCellValue(model.getTypeofIntervention());
            row.createCell(18).setCellValue(model.getHistoryofStroke());
            row.createCell(19).setCellValue(model.getTypeofStroke());
            row.createCell(20).setCellValue(model.getAntiplatelettherapy());
            row.createCell(21).setCellValue(model.getAntiplatelettherapyYes());
            row.createCell(22).setCellValue(model.getPriorHistoryCKD());
            row.createCell(23).setCellValue(model.getStageofCKD());
        }
    }
}
