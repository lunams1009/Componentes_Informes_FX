/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.luna.componentesjavafx;

/**
 *
 * @author Luna
 */
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class EtiquetaImagen extends Label {
    
    private double tamaño = 1.0;
    private ImageView imagenView;
    
    public EtiquetaImagen() {
        this("HAZ CLIC");
    }
    
    public EtiquetaImagen(String texto) {
        super(texto);
        
        try {
            Image img = new Image(getClass().getResourceAsStream("gato.png"));
            imagenView = new ImageView(img);
            imagenView.setFitWidth(30);
            imagenView.setFitHeight(30);
            setGraphic(imagenView);
        } catch (Exception e) {
            setText(texto);
        }
        
        // Estilo básico
        setStyle("-fx-background-color: lightblue; -fx-padding: 10; -fx-border-color: gray;");
        
        // Eventos
        setOnMouseClicked(this::cuandoClick);
    }
    
    private void cuandoClick(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY) {
            // Click izquierdo más grande
            tamaño = tamaño + 0.2;
        } else if (e.getButton() == MouseButton.SECONDARY) {
            // Click derecho más pequeño
            tamaño = tamaño - 0.2;
        }
        
        setScaleX(tamaño);
        setScaleY(tamaño);
    }
}