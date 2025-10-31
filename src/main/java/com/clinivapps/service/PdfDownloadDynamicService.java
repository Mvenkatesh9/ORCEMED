package com.clinivapps.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clinivapps.entity.UserEntity;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

@Service("pdfService")
@Transactional
public class PdfDownloadDynamicService {

	public ByteArrayInputStream generateUserRolePdf(List<UserEntity> users, String roleName) {
	    Document document = new Document();
	    ByteArrayOutputStream out = new ByteArrayOutputStream();

	    try {
	        PdfWriter writer = PdfWriter.getInstance(document, out);

	        // Set event for handling header and footer directly in this method
	        writer.setPageEvent(new PdfPageEventHelper() {
	            @Override
	            public void onEndPage(PdfWriter writer, Document document) {
	                PdfContentByte cb = writer.getDirectContent();
	                Font headerFont = new Font(Font.FontFamily.TIMES_ROMAN, 20, Font.BOLD);
	                Font footerFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.ITALIC);

	                // Add Header
	                Phrase header = new Phrase("User and " + roleName + " Details", headerFont);
	                ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, header,
	                        (document.right() - document.left()) / 2 + document.leftMargin(), document.top() + 10, 0);

	                // Add Footer (Clinivi Health Tech)
	                Phrase footer = new Phrase("Clinivi Health Tech", footerFont);
	                ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, footer,
	                        (document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 10, 0);

	                // Add page numbers
	                ColumnText.showTextAligned(cb, Element.ALIGN_CENTER,
	                        new Phrase(String.format("Page %d", writer.getPageNumber()), footerFont),
	                        (document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 25, 0);
	            }
	        });

	        document.open();

	        // User table
	        PdfPTable userTable = createUserTable(users);
	        userTable.setHeaderRows(1); // Ensure headers repeat on page breaks
	        document.add(userTable);
	        document.add(new Paragraph(" ")); // Space between tables

	        // Role-specific table or message if no details available
//	        if (roleDetails != null && !roleDetails.isEmpty()) {
//	            PdfPTable roleTable = createRoleTable(roleDetails, roleName);
//	            roleTable.setHeaderRows(1); // Ensure headers repeat on page breaks
//	            document.add(roleTable);
//	        } else {
//	            Paragraph noDataMessage = new Paragraph("No " + roleName + " details available.");
//	            noDataMessage.setAlignment(Element.ALIGN_CENTER);
//	            document.add(noDataMessage);
//	        }

	        document.close();
	    } catch (DocumentException e) {
	        e.printStackTrace();
	    }

	    return new ByteArrayInputStream(out.toByteArray());
	}
	
	private PdfPTable createUserTable(List<UserEntity> users) throws DocumentException {
	    if (users == null) {
	        throw new IllegalArgumentException("No user details available.");
	    }

	    // Get the number of columns, excluding security and role fields
	    int userTableColumns = getUserTableColumnCount(users);
	    PdfPTable userTable = new PdfPTable(userTableColumns);
	    userTable.setWidthPercentage(100);
	    userTable.setWidths(getEqualColumnWidths(userTableColumns));
	    Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);
	    Font smallFont = new Font(Font.FontFamily.TIMES_ROMAN, 10);

	    // Add headers while skipping the "security" and "role" fields
	    addUserTableHeaders(userTable, users.get(0).getClass(), boldFont);
	    userTable.setHeaderRows(1);
	   
	    // Add user data while skipping the "security" and "role" fields
	    for (UserEntity user : users) {
	        addUserTableData(userTable, user, smallFont);
	    }
	    return userTable;
	}
	private int getUserTableColumnCount(List<UserEntity> users) {
	    // Count fields excluding "security" and "role"
	    int count = 0;
	    for (Field field : users.get(0).getClass().getDeclaredFields()) {
	        if (!field.getName().equalsIgnoreCase("security") && !field.getName().equalsIgnoreCase("role")) {
	            count++;
	        }
	    }
	    return count;
	}
	private void addUserTableHeaders(PdfPTable table, Class<?> userClass, Font boldFont) {
	    for (Field field : userClass.getDeclaredFields()) {
	        // Add header only if it's not "security" or "role"
	        if (!field.getName().equalsIgnoreCase("security") && !field.getName().equalsIgnoreCase("role")) {
	            addCellToTable(table, field.getName(), boldFont);
	        }
	    }
	}
	private void addUserTableData(PdfPTable table, UserEntity user, Font smallFont) {
	    for (Field field : user.getClass().getDeclaredFields()) {
	        field.setAccessible(true);  // Make private fields accessible
	        try {
	            // Skip "security" and "role" fields
	            if (!field.getName().equalsIgnoreCase("security") && !field.getName().equalsIgnoreCase("role")) {
	                Object value = field.get(user);  // Get field value
	                addCellToTable(table, value != null ? value.toString() : "N/A", smallFont);
	            }
	        } catch (IllegalAccessException e) {
	            e.printStackTrace();
	        }
	    }
	}
	private void addCellToTable(PdfPTable table, String text, Font font) {
	    PdfPCell cell = new PdfPCell(new Phrase(text, font));
	    cell.setPadding(5);
	    table.addCell(cell);
	}
	private int[] getEqualColumnWidths(int columnCount) {
	    int[] widths = new int[columnCount];
	    for (int i = 0; i < columnCount; i++) {
	        widths[i] = 1;  // Set equal widths for all columns
	    }
	    return widths;
	}
	private PdfPTable createRoleTable(List<?> roleDetails, String roleName) throws DocumentException {
	    if (roleDetails == null || roleDetails.isEmpty()) {
	        throw new IllegalArgumentException("No role details available.");
	    }
	    int roleTableColumns = getRoleTableColumnCount(roleDetails);
	    PdfPTable roleTable = new PdfPTable(roleTableColumns);
	    roleTable.setWidthPercentage(100);
	    roleTable.setWidths(getEqualColumnWidths(roleTableColumns));
	    Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);
	    Font smallFont = new Font(Font.FontFamily.TIMES_ROMAN, 10);
	    addRoleTableHeaders(roleTable, roleDetails.get(0).getClass(), boldFont);
	    roleTable.setHeaderRows(1);
	    for (Object roleDetail : roleDetails) {
	        addRoleTableData(roleTable, roleDetail, smallFont);
	    }

	    return roleTable;
	}
	private void addRoleTableHeaders(PdfPTable table, Class<?> roleClass, Font boldFont) {
	    for (Field field : roleClass.getDeclaredFields()) {
	        if (!field.getName().equalsIgnoreCase("user")) {
	            addCellToTable(table, field.getName(), boldFont);
	        }
	    }
	}
	private void addRoleTableData(PdfPTable table, Object roleDetail, Font smallFont) {
	    for (Field field : roleDetail.getClass().getDeclaredFields()) {
	        field.setAccessible(true);  
	        try {
	            if (!field.getName().equalsIgnoreCase("user")) {
	                Object value = field.get(roleDetail); 
	                addCellToTable(table, value != null ? value.toString() : "N/A", smallFont);
	            }
	        } catch (IllegalAccessException e) {
	            e.printStackTrace();
	        }
	    }
	}
	private int getRoleTableColumnCount(List<?> roleDetails) {
	    if (roleDetails.isEmpty()) {
	        return 0;  
	    }
	    int count = 0;
	    for (Field field : roleDetails.get(0).getClass().getDeclaredFields()) {
	        if (!field.getName().equalsIgnoreCase("user")) {
	            count++;
	        }
	    }
	    return count;
	}
}


