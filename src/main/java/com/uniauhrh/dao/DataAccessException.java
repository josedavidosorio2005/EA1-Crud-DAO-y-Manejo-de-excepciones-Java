// Declaración del paquete de acceso a datos
package com.uniauhrh.dao;

/**
 * Excepción personalizada para errores de acceso a datos.
 * Es una excepción "unchecked" (no verificada) porque extiende RuntimeException.
 * Esto significa que no es obligatorio capturarla con try-catch, pero se puede hacer.
 * Se usa para envolver excepciones SQL y proporcionar mensajes más claros.
 */
public class DataAccessException extends RuntimeException {
    /**
     * Constructor que recibe un mensaje y la causa original del error.
     * @param message Mensaje descriptivo del error
     * @param cause Excepción original que causó este error (por ejemplo, SQLException)
     */
    public DataAccessException(String message, Throwable cause) { 
        // Llama al constructor de la clase padre (RuntimeException) con mensaje y causa
        super(message, cause); 
    }
    
    /**
     * Constructor que recibe solo un mensaje de error.
     * @param message Mensaje descriptivo del error
     */
    public DataAccessException(String message) { 
        // Llama al constructor de la clase padre con solo el mensaje
        super(message); 
    }
}
