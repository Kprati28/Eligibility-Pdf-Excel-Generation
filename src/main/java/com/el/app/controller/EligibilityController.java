package com.el.app.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.el.app.entity.EligibilityEntity;
import com.el.app.report.ExcelGenerator;
import com.el.app.report.PdfGenerator;
import com.el.app.service.EligibilityService;
import com.lowagie.text.DocumentException;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class EligibilityController {

	private final PdfGenerator pdfgenerator;
	private final EligibilityService eService;

	@GetMapping(value = "/pdf")
	public void generatePdf(HttpServletResponse response) throws DocumentException, IOException {

		response.setContentType("application/pdf");

		String headerkey = "Content-Disposition";
		String headervalue = "attchement;filename = Eligibility Report.pdf";
		response.setHeader(headerkey, headervalue);

		List<EligibilityEntity> elist = eService.getAllEligibleapplicant();
		PdfGenerator.generatePdf(elist, response);
	}

	@GetMapping(value = "/excel")
	public void generateExcel(HttpServletResponse response) {
		response.setContentType("application/octate-stream");

		String headerkey = "Content-Disposition";
		String headervalue = "attchement;filename = Eligibility Report.xls";
		response.setHeader(headerkey, headervalue);

		List<EligibilityEntity> ellist = eService.getAllEligibleapplicant();
	    ExcelGenerator.generateExcel(ellist,response);
	}
}
