/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.luna.componentesjavafx;

/**
 *
 * @author Luna
 */
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;

public class BotonPersonalizado extends Button {
    
    public BotonPersonalizado(){
        this("Botón");
    }

    public BotonPersonalizado(String texto) {
        super(texto);
        configurarEventos();
    }

    private void configurarEventos() {
        setOnMouseEntered(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                cuandoEntraRaton(event);
            }
        });

        setOnMouseExited(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                cuandoSaleRaton(event);
            }
        });
    }

    private void cuandoEntraRaton(MouseEvent e) {
        setStyle("-fx-background-color: lightblue;");
    }

    private void cuandoSaleRaton(MouseEvent e) {
        setStyle("-fx-background-color: lightgray;");
    }
}
