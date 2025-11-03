package com.tecsup.PRJ_CRUD_SPRING_BOOT.views;


import java.util.List;
import java.util.Map;

import com.tecsup.PRJ_CRUD_SPRING_BOOT.domain.entities.Curso;

import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component("curso/ver.xlsx")
public class CursoXlsView extends AbstractXlsxView {

    @Override
    protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
                                      HttpServletResponse response) throws Exception {

        response.setHeader("Content-Disposition", "attachment; filename=\"curso_view.xlsx\"");
        List<Curso> cursos = (List<Curso>)model.get("cursos");
        Sheet sheet = workbook.createSheet("Lista de Cursos");

        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellValue("Lista de Cursos");

        row = sheet.createRow(2);
        cell = row.createCell(0);

        CellStyle theaderStyle = workbook.createCellStyle();
        theaderStyle.setBorderBottom(BorderStyle.MEDIUM);
        theaderStyle.setBorderTop(BorderStyle.MEDIUM);
        theaderStyle.setBorderRight(BorderStyle.MEDIUM);
        theaderStyle.setBorderLeft(BorderStyle.MEDIUM);
        theaderStyle.setFillForegroundColor(IndexedColors.GOLD.getIndex());
        theaderStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        CellStyle tbodyStyle = workbook.createCellStyle();
        tbodyStyle.setBorderBottom(BorderStyle.THIN);
        tbodyStyle.setBorderTop(BorderStyle.THIN);
        tbodyStyle.setBorderRight(BorderStyle.THIN);
        tbodyStyle.setBorderLeft(BorderStyle.THIN);

        // Fila de encabezados (Headers)
        int rownum = 2; // Ya se creó la fila 2 para el encabezado (Headers)

        Row header = sheet.createRow(rownum);
        header.createCell(0).setCellValue("id");
        header.createCell(1).setCellValue("nombre");
        header.createCell(2).setCellValue("creditos");

        header.getCell(0).setCellStyle(theaderStyle);
        header.getCell(1).setCellStyle(theaderStyle);
        header.getCell(2).setCellStyle(theaderStyle);

        rownum = 2; // Error en el código original: 'rownum = 6' no tiene sentido si la fila 2 se acaba de usar. Se asume que 'rownum' debe ser el índice de la siguiente fila de datos, por lo que debería ser '3'. Sin embargo, se respeta el código tal como está en la imagen, aunque parezca incorrecto para el bucle.

        for (Curso curso: cursos) {
            rownum++; // La fila del encabezado es '2'. Los datos empiezan en '3'.
            row = sheet.createRow(rownum);

            // Columna 0: ID
            cell = row.createCell(0);
            cell.setCellValue(curso.getId());
            cell.setCellStyle(tbodyStyle);

            // Columna 1: Nombre
            cell = row.createCell(1);
            cell.setCellValue(curso.getNombre());
            cell.setCellStyle(tbodyStyle);

            // Columna 2: Créditos
            cell = row.createCell(2);
            cell.setCellValue(curso.getCreditos());
            cell.setCellStyle(tbodyStyle);
        }
    }
}