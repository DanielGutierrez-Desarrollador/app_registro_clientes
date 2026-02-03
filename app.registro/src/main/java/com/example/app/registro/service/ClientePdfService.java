package com.example.app.registro.service;

import com.example.app.registro.entity.Cliente;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.util.List;

import static com.lowagie.text.FontFactory.getFont;

@Service
public class ClientePdfService {

    @SuppressWarnings("unchecked")
    public byte[] generarPdf(List<Cliente> listadoClientes) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document();

        document.setPageSize(PageSize.LETTER.rotate());
        document.setMargins(20, 20, 40, 20);
        document.open();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Título

            PdfPTable tablaTitulo = new PdfPTable(1);
            PdfPCell celda = null;

            //Fuente, tamaño y color para cada celda
            Font fuenteTitulo = getFont("Arial", 18, Color.WHITE);
            Font fuenteTituloColumnas = getFont("Arial", 14, Color.WHITE);
            Font fuenteDataCeldas = getFont("Mono space", 12, Color.BLACK);

            celda = new PdfPCell(new Phrase("LISTADO GENERAL DE CLIENTES", fuenteTitulo));
            celda.setBorder(0);
            celda.setBackgroundColor(new Color(22, 67, 148));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(20);

            tablaTitulo.addCell(celda);
            tablaTitulo.setSpacingAfter(30);

            // Tabla con 6 columnas
            PdfPTable tablaClientes = new PdfPTable(6);
            tablaClientes.setWidths(new float[] {0.8f, 2f, 2f, 2.5f, 3.5f, 1.5f});



            //Visualizacion y Estilo del Encabezado
            celda = new PdfPCell(new Phrase("ID", fuenteTituloColumnas));
            celda.setBackgroundColor(new Color(159, 168, 189));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(10);
            tablaClientes.addCell(celda);

            celda = new PdfPCell(new Phrase("Nombre", fuenteTituloColumnas));
            celda.setBackgroundColor(new Color(159, 168, 189));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(10);
            tablaClientes.addCell(celda);

            celda = new PdfPCell(new Phrase("Apellido", fuenteTituloColumnas));
            celda.setBackgroundColor(new Color(159, 168, 189));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(10);
            tablaClientes.addCell(celda);

            celda = new PdfPCell(new Phrase("Telefono", fuenteTituloColumnas));
            celda.setBackgroundColor(new Color(159, 168, 189));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(10);
            tablaClientes.addCell(celda);

            celda = new PdfPCell(new Phrase("Email", fuenteTituloColumnas));
            celda.setBackgroundColor(new Color(159, 168, 189));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(10);
            tablaClientes.addCell(celda);

            celda = new PdfPCell(new Phrase("Ciudad", fuenteTituloColumnas));
            celda.setBackgroundColor(new Color(159, 168, 189));
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setVerticalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(10);
            tablaClientes.addCell(celda);

            // Filas

            for (Cliente cliente : listadoClientes){

                celda = new PdfPCell(new Phrase(cliente.getIdCliente().toString(), fuenteDataCeldas));
                celda.setPadding(5);
                tablaClientes.addCell(celda);

                celda = new PdfPCell(new Phrase(cliente.getNombre(), fuenteDataCeldas));
                celda.setPadding(5);
                tablaClientes.addCell(celda);

                celda = new PdfPCell(new Phrase(cliente.getApellido(), fuenteDataCeldas));
                celda.setPadding(5);
                tablaClientes.addCell(celda);

                celda = new PdfPCell(new Phrase(cliente.getTelefono(), fuenteDataCeldas));
                celda.setPadding(5);
                tablaClientes.addCell(celda);

                celda = new PdfPCell(new Phrase(cliente.getEmail(), fuenteDataCeldas));
                celda.setPadding(5);
                tablaClientes.addCell(celda);

                celda = new PdfPCell(new Phrase(cliente.getCiudad().getCiudad(), fuenteDataCeldas));
                celda.setPadding(5);
                tablaClientes.addCell(celda);

            }

            /*
            for (Cliente c : clientes) {
                tablaClientes.addCell(String.valueOf(c.getIdCliente()));
                tablaClientes.addCell(c.getNombre());
                tablaClientes.addCell(c.getApellido());
                tablaClientes.addCell(c.getTelefono());
                tablaClientes.addCell(c.getEmail());
                tablaClientes.addCell(
                        c.getCiudad() != null ? c.getCiudad().getCiudad() : "Sin ciudad"
                );
            }
            */

            // Agregar tabla al documento
            document.add(tablaTitulo);
            document.add(tablaClientes);

            document.close();

        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF", e);
        }

        return out.toByteArray();
    }

}
