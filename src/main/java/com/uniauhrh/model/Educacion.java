// Declaración del paquete de modelos
package com.uniauhrh.model;

/**
 * Clase que representa la información educativa de un funcionario.
 * Almacena los datos de estudios realizados (universidad, nivel, título).
 * Se relaciona con Funcionario mediante funcionarioId (clave foránea).
 */
public class Educacion {
    // ID único del registro de educación (clave primaria)
    private Integer id;
    
    // ID del funcionario al que pertenece este registro educativo (clave foránea)
    private Integer funcionarioId;
    
    // Nombre de la universidad o institución educativa
    private String universidad;
    
    // Nivel de estudio (técnico, pregrado, posgrado, etc.)
    private String nivelEstudio;
    
    // Título obtenido (Ingeniero, Licenciado, etc.)
    private String titulo;

    /**
     * Constructor vacío por defecto.
     */
    public Educacion() {}

    // ==================== GETTERS Y SETTERS ====================
    
    /** Obtiene el ID del registro educativo */
    public Integer getId() { return id; }
    /** Establece el ID del registro educativo */
    public void setId(Integer id) { this.id = id; }
    
    /** Obtiene el ID del funcionario asociado */
    public Integer getFuncionarioId() { return funcionarioId; }
    /** Establece el ID del funcionario asociado */
    public void setFuncionarioId(Integer funcionarioId) { this.funcionarioId = funcionarioId; }
    
    /** Obtiene el nombre de la universidad */
    public String getUniversidad() { return universidad; }
    /** Establece el nombre de la universidad */
    public void setUniversidad(String universidad) { this.universidad = universidad; }
    
    /** Obtiene el nivel de estudio */
    public String getNivelEstudio() { return nivelEstudio; }
    /** Establece el nivel de estudio */
    public void setNivelEstudio(String nivelEstudio) { this.nivelEstudio = nivelEstudio; }
    
    /** Obtiene el título obtenido */
    public String getTitulo() { return titulo; }
    /** Establece el título obtenido */
    public void setTitulo(String titulo) { this.titulo = titulo; }
}
