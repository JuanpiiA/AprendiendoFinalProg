package edu.usal.jdbc.excepciones;

public class ExcepcionGeneral extends RuntimeException {
    public ExcepcionGeneral(String message, Throwable causa) {
        super(message);
    }
}
