package com.el.app.report;

import java.awt.Color;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.el.app.entity.EligibilityEntity;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Component
public class PdfGenerator {

	public static void generatePdf(List<EligibilityEntity> elist, HttpServletResponse response)
			throws DocumentException, IOException {

		Document d = new Document();

		PdfWriter pdfwriter = PdfWriter.getInstance(d, response.getOutputStream());

		d.open();

		// ByteArrayOutputStream out = new ByteArrayOutputStream();

		/* ---------- LOGO ---------- */
		Image logo = Image.getInstance(new ClassPathResource("/static/abc logo.png").getURL());
		logo.scaleToFit(80, 80);
		logo.setAlignment(Image.ALIGN_LEFT);
		d.add(logo);

		/* ---------- COMPANY DETAILS ---------- */
		Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
		Font textFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

		Paragraph companyName = new Paragraph("ABC Technologies Pvt Ltd", titleFont);
		companyName.setSpacingBefore(10);
		companyName.setSpacingAfter(5);
		d.add(companyName);

		Paragraph companyId = new Paragraph("Company ID : ABC-IND-2025", textFont);
		d.add(companyId);

		Paragraph address = new Paragraph(
				"Address:\n" + "3rd Floor, Tech Park,\n" + "Baner, Pune,\n" + "Maharashtra - 411045\n" + "India",
				textFont);
		address.setSpacingBefore(10);
		d.add(address);

		Font font = new Font(Font.HELVETICA, 14, Font.BOLDITALIC, Color.black);
		Paragraph para = new Paragraph("Eligibility Report", font);
		d.add(para);

		List<String> colname = Arrays.asList("Eligibility Id", "Eligibility Casenum", "Eligibility planName",
				"Eligibility planStatus", "Eligibility holderName", "Eligibility benefitAmt",
				"Eligibility denialReason", "Eligibility startDate", "Eligibility endDate", "Eligibility holderSsn");

		PdfPTable table = new PdfPTable(10);

		for (int i = 0; i < 10; i++) {
			PdfPCell cell = new PdfPCell(new Phrase(colname.get(i)));
			cell.setBackgroundColor(Color.yellow);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
		}

		for (EligibilityEntity e : elist) {
			table.addCell(String.valueOf(e.getEId()));
			table.addCell(String.valueOf(e.getCaseNum()));
			table.addCell(e.getPlanName());
			table.addCell(e.getPlanStatus());
			table.addCell(e.getHolderName());
			table.addCell(String.valueOf(e.getBenefitAmt()));
			table.addCell(e.getDenialReason());
			table.addCell(String.valueOf(e.getStartDate()));
			table.addCell(String.valueOf(e.getEndDate()));
			table.addCell(String.valueOf(e.getHolderSsn()));
		}
		d.add(table);
		d.close();
		pdfwriter.close();

	}

}
