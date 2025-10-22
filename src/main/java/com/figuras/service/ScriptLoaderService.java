package com.figuras.service;

import com.figuras.model.IFigura;
import groovy.lang.GroovyClassLoader;

public class ScriptLoaderService {

    public IFigura cargarFiguraDesdeScript(String codigoGroovy) throws Exception {
        GroovyClassLoader loader = new GroovyClassLoader();
        Class<?> clazz = loader.parseClass(codigoGroovy);
        Object obj = clazz.getDeclaredConstructor().newInstance();

        if (obj instanceof IFigura figura) {
            return figura;
        } else {
            throw new IllegalArgumentException("El script no implementa IFigura");
        }
    }
}
