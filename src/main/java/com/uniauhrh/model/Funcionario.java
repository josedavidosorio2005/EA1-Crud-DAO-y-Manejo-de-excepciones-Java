// Declaración del paquete de modelos (clases que representan datos)
package com.uniauhrh.model;

/**
 * Clase que representa un funcionario en el sistema.
 * Es un POJO (Plain Old Java Object) que contiene todos los datos de un empleado.
 * Cada atributo corresponde a una columna en la tabla "funcionarios" de la base de datos.
 */
public class Funcionario {
    // Identificador único del funcionario en la base de datos (clave primaria)
    private Integer id;
    
    // Tipo de documento de identificación (CC, TI, CE, etc.)
    private String tipoIdentificacion;
    
    // Número del documento de identificación
    private String numeroIdentificacion;
    
    // Nombres del funcionario
    private String nombres;
    
    // Apellidos del funcionario
    private String apellidos;
    
    // Estado civil (soltero, casado, etc.)
    private String estadoCivil;
    
    // Sexo del funcionario (M/F)
    private String sexo;
    
    // Dirección de residencia
    private String direccion;
    
    // Número de teléfono de contacto
    private String telefono;
    
    // Fecha de nacimiento en formato yyyy-MM-dd (ejemplo: 1990-05-15)
    private String fechaNacimiento;

    /**
     * Constructor vacío por defecto.
     * Necesario para crear instancias sin inicializar los campos.
     */
    public Funcionario() {}

    /**
     * Constructor con los campos principales.
     * Útil para crear objetos con datos iniciales.
     */
    public Funcionario(Integer id, String tipoIdentificacion, String numeroIdentificacion, String nombres, String apellidos, String fechaNacimiento) {
        this.id = id;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
    }

    // ==================== GETTERS Y SETTERS ====================
    // Métodos para obtener (get) y establecer (set) los valores de cada atributo
    // Siguen el patrón JavaBean para compatibilidad con frameworks
    
    /** Obtiene el ID del funcionario */
    public Integer getId() { return id; }
    /** Establece el ID del funcionario */
    public void setId(Integer id) { this.id = id; }
    
    /** Obtiene el tipo de identificación */
    public String getTipoIdentificacion() { return tipoIdentificacion; }
    /** Establece el tipo de identificación */
    public void setTipoIdentificacion(String tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }
    
    /** Obtiene el número de identificación */
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    /** Establece el número de identificación */
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }
    
    /** Obtiene los nombres del funcionario */
    public String getNombres() { return nombres; }
    /** Establece los nombres del funcionario */
    public void setNombres(String nombres) { this.nombres = nombres; }
    
    /** Obtiene los apellidos del funcionario */
    public String getApellidos() { return apellidos; }
    /** Establece los apellidos del funcionario */
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    /** Obtiene el estado civil */
    public String getEstadoCivil() { return estadoCivil; }
    /** Establece el estado civil */
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    
    /** Obtiene el sexo del funcionario */
    public String getSexo() { return sexo; }
    /** Establece el sexo del funcionario */
    public void setSexo(String sexo) { this.sexo = sexo; }
    
    /** Obtiene la dirección de residencia */
    public String getDireccion() { return direccion; }
    /** Establece la dirección de residencia */
    public void setDireccion(String direccion) { this.direccion = direccion; }
    
    /** Obtiene el número de teléfono */
    public String getTelefono() { return telefono; }
    /** Establece el número de teléfono */
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    /** Obtiene la fecha de nacimiento */
    public String getFechaNacimiento() { return fechaNacimiento; }
    /** Establece la fecha de nacimiento */
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    /**
     * Representación en texto del funcionario.
     * Sobrescribe el método toString() para mostrar información legible.
     * @return String con formato: "ID: Nombres Apellidos (NumeroID)"
     */
    @Override
    public String toString() {
        return id + ": " + nombres + " " + apellidos + " (" + numeroIdentificacion + ")";
    }
}
