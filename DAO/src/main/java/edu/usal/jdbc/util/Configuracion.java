package edu.usal.jdbc.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Configuracion {

    private static Configuracion instancia;
    private Properties props;

    private Configuracion() {
        props = new Properties();
        try (InputStream in = Configuracion.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("No se encontró config.properties en el classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Error cargando config.properties", e);
        }
    }

    private static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public static String get(String key) {
        return getInstancia().props.getProperty(key);
    }
}
