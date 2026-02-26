package com.luna.componentesjavafx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartUtils;
import org.jfree.data.category.DefaultCategoryDataset;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.PDPage;  
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

import java.io.File;
import java.io.IOException;

public class PrimaryController {

    @FXML
    private Label etiquetaInfo;

    @FXML
    private void generarInforme() throws IOException {
        // Crear gráfico
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(10, "Ventas", "Enero");
        dataset.addValue(15, "Ventas", "Febrero");
        dataset.addValue(20, "Ventas", "Marzo");
        JFreeChart chart = ChartFactory.createBarChart("Ventas Mensuales", "Mes", "Ventas", dataset);
        File chartFile = new File("grafico.png");
        ChartUtils.saveChartAsPNG(chartFile, chart, 600, 400);
        
        // Crear PDF
        PDDocument documento = new PDDocument();
        PDPage pagina = new PDPage();
        documento.addPage(pagina);
        PDImageXObject imagen = PDImageXObject.createFromFile("grafico.png", documento);
        try (PDPageContentStream contenido = new PDPageContentStream(documento, pagina)) {
            contenido.drawImage(imagen, 100, 400, imagen.getWidth() / 2, imagen.getHeight() / 2);
        }
        documento.save("informe.pdf");
        documento.close();
        etiquetaInfo.setText("Informe generado: informe.pdf");
    }
}