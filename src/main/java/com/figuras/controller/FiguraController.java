package com.figuras.controller;

import com.figuras.model.IFigura;
import com.figuras.service.FiguraFactory;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/figuras")
public class FiguraController {

    @PostMapping(value = "/crear", consumes = "application/json", produces = "application/json")
    public Map<String, Object> crearFigura(
            @RequestParam String tipo,
            @RequestBody Map<String, Object> parametros) {

        try {
            IFigura figura = FiguraFactory.crearFigura(tipo, parametros);
            return Map.of(
                    "nombre", figura.getNombre(),
                    "area", figura.calcularArea(),
                    "perimetro", figura.calcularPerimetro()
            );
        } catch (Exception e) {
            return Map.of("error", e.getMessage());
        }
    }
}
