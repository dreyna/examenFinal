/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.examen.service;

/**
 *
 * @author Admin
 */

import com.example.examen.entity.Alumno;
import java.io.IOException;
import java.util.List;
import org.springframework.stereotype.Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import com.itextpdf.text.Document;


import jakarta.servlet.http.HttpServletResponse;
import java.time.format.DateTimeFormatter;

@Service
public class ExportService {
    public void exportToExcel(HttpServletResponse response, List<Alumno> alumnos) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Empleados");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombres");
        header.createCell(2).setCellValue("Apellidos");
        header.createCell(3).setCellValue("Sueldo");

        int rowNum = 1;
        for (Alumno a : alumnos) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(a.getId().toString());
            row.createCell(1).setCellValue(a.getNombre());
            row.createCell(2).setCellValue(a.getApellidos());
            row.createCell(3).setCellValue(a.getFechaNacimiento());
        }

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=alumnos.xlsx");
        workbook.write(response.getOutputStream());
        workbook.close();
    }

    public void exportToPdf(HttpServletResponse response, List<Alumno> alumnos) throws IOException, DocumentException {
        Document document = new Document();
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=alumnos.pdf");
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();

        PdfPTable table = new PdfPTable(4);
        table.addCell("ID");
        table.addCell("Nombre");
        table.addCell("Apellidos");
        table.addCell("Fecha Nac");

        for (Alumno a : alumnos) {
            table.addCell(String.valueOf(a.getId()));
            table.addCell(a.getNombre());
            table.addCell(a.getApellidos());
            table.addCell(a.getFechaNacimiento().format(DateTimeFormatter.ISO_DATE));
        }

        document.add(table);
        document.close();
    }

}