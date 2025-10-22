package com.figuras.service;

import com.figuras.model.*;

import java.util.Map;

public class FiguraFactory {

    public static IFigura crearFigura(String tipo, Map<String, Object> parametros) {
        switch (tipo.toLowerCase()) {
            case "circulo":
                double radio = Double.parseDouble(parametros.get("radio").toString());
                return new Circulo(radio);

            case "rectangulo":
                double ancho = Double.parseDouble(parametros.get("ancho").toString());
                double alto = Double.parseDouble(parametros.get("alto").toString());
                return new Rectangulo(ancho, alto);

            case "triangulo":
                double base = Double.parseDouble(parametros.get("base").toString());
                double altura = Double.parseDouble(parametros.get("altura").toString());
                return new Triangulo(base, altura);

            default:
                throw new IllegalArgumentException("Tipo de figura no soportado: " + tipo);
        }
    }
}
