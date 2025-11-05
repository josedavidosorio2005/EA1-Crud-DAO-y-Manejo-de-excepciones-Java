// Declaración del paquete de modelos
package com.uniauhrh.model;

/**
 * Clase que representa un miembro del grupo familiar de un funcionario.
 * Almacena información sobre familiares (nombre, parentesco, etc.).
 * Se relaciona con Funcionario mediante funcionarioId (clave foránea).
 */
public class GrupoFamiliar {
    // ID único del registro del familiar (clave primaria)
    private Integer id;
    
    // ID del funcionario al que pertenece este familiar (clave foránea)
    private Integer funcionarioId;
    
    // Nombre completo del familiar
    private String nombre;
    
    // Relación de parentesco (padre, madre, hijo, cónyuge, etc.)
    private String parentesco;
    
    // Sexo del familiar (M/F)
    private String sexo;
    
    // Fecha de nacimiento del familiar
    private String fechaNacimiento;

    /**
     * Constructor vacío por defecto.
     */
    public GrupoFamiliar() {}

    // ==================== GETTERS Y SETTERS ====================
    
    /** Obtiene el ID del registro del familiar */
    public Integer getId() { return id; }
    /** Establece el ID del registro del familiar */
    public void setId(Integer id) { this.id = id; }
    
    /** Obtiene el ID del funcionario asociado */
    public Integer getFuncionarioId() { return funcionarioId; }
    /** Establece el ID del funcionario asociado */
    public void setFuncionarioId(Integer funcionarioId) { this.funcionarioId = funcionarioId; }
    
    /** Obtiene el nombre del familiar */
    public String getNombre() { return nombre; }
    /** Establece el nombre del familiar */
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    /** Obtiene el parentesco con el funcionario */
    public String getParentesco() { return parentesco; }
    /** Establece el parentesco con el funcionario */
    public void setParentesco(String parentesco) { this.parentesco = parentesco; }
    
    /** Obtiene el sexo del familiar */
    public String getSexo() { return sexo; }
    /** Establece el sexo del familiar */
    public void setSexo(String sexo) { this.sexo = sexo; }
    
    /** Obtiene la fecha de nacimiento del familiar */
    public String getFechaNacimiento() { return fechaNacimiento; }
    /** Establece la fecha de nacimiento del familiar */
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}
