package com.example.app.registro.service;

import com.example.app.registro.entity.Cliente;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ClienteExcelService {

    public byte[] generarExcel(List<Cliente> listaClientes){

        //Workbook -> representa el archivo Excel completo (.xlsx)
        Workbook workbook = new XSSFWorkbook();

        //Hoja dentro de Excel
        Sheet sheet = workbook.createSheet("listaClientes");

        //Estilo para encabezado
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);

        //Fila de encabezados
        Row headerRow = sheet.createRow(0);

        String[] columnas = {
                "Id", "Nombre", "Apellido", "Telefono", "Email", "Ciudad"
        };

        for (int i = 0; i < columnas.length; i++){
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columnas[i]);
            cell.setCellStyle(headerStyle);
        }

        //Cargar Datos
        int rowNum = 1;

        for (Cliente c : listaClientes){

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(c.getIdCliente());
            row.createCell(1).setCellValue(c.getNombre());
            row.createCell(2).setCellValue(c.getApellido());
            row.createCell(3).setCellValue(c.getTelefono());
            row.createCell(4).setCellValue(c.getEmail());

            // Evita NullPointerException
            row.createCell(5).setCellValue(
                    c.getCiudad() != null ? c.getCiudad().getCiudad() : "Sin ciudad"
            );
        }

        //Ajustar ancho de columna
        for(int i = 0; i < columnas.length; i++){
            sheet.autoSizeColumn(i);
        }

        // 7️⃣ Convertir a byte[]
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            workbook.write(out);
            workbook.close();

            return out.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("Error al generar el archivo Excel", e);
        }

    }

}
