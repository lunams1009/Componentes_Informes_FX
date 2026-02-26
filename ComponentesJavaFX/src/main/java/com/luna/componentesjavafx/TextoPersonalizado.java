/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.luna.componentesjavafx;

/**
 *
 * @author Luna
 */
import javafx.scene.control.TextField;

public class TextoPersonalizado extends TextField {
    
    public TextoPersonalizado(){
        this("");
    }

    public TextoPersonalizado(String textoInicial) {
        super(textoInicial);
        textProperty().addListener((observa, viejo, nuevo) -> {
            if (nuevo.length() > 10) {
                setStyle("-fx-text-fill: blue;");
            } else {
                setStyle("-fx-text-fill: black;");
            }
        });
    }
}
