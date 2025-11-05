// Declaración del paquete donde se encuentra esta clase (capa de acceso a datos)
package com.uniauhrh.dao;

// Importa la clase que gestiona las conexiones a la base de datos
import com.uniauhrh.db.Database;
// Importa el modelo de datos Funcionario
import com.uniauhrh.model.Funcionario;

// Importa clases necesarias para trabajar con base de datos SQL
import java.sql.Connection;           // Representa la conexión a la base de datos
import java.sql.PreparedStatement;    // Permite ejecutar consultas SQL preparadas (seguras contra SQL injection)
import java.sql.ResultSet;            // Representa el conjunto de resultados de una consulta
import java.sql.SQLException;         // Excepción para errores de SQL
import java.util.ArrayList;           // Implementación de lista dinámica
import java.util.List;                // Interfaz de lista

/**
 * DAO (Data Access Object) para la entidad Funcionario.
 * Contiene todos los métodos para realizar operaciones CRUD en la base de datos.
 * CRUD = Create (insertar), Read (leer), Update (actualizar), Delete (eliminar)
 */
public class FuncionarioDAO {

    /**
     * Inserta un nuevo funcionario en la base de datos.
     * @param f Objeto Funcionario con los datos a insertar
     * @return El mismo objeto Funcionario pero con el ID generado asignado
     */
    public Funcionario insert(Funcionario f) {
        // Consulta SQL para insertar un nuevo registro. Los ? son parámetros que se llenan después
        String sql = "INSERT INTO funcionarios(tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento) VALUES (?,?,?,?,?,?,?,?,?)";
        
        // try-with-resources: cierra automáticamente la conexión y el statement al terminar
        // Obtiene conexión y crea PreparedStatement configurado para retornar las claves generadas (IDs)
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            // Asigna cada valor del objeto Funcionario a los parámetros de la consulta (? son reemplazados)
            ps.setString(1, f.getTipoIdentificacion());   // Parámetro 1: tipo de identificación
            ps.setString(2, f.getNumeroIdentificacion()); // Parámetro 2: número de identificación
            ps.setString(3, f.getNombres());              // Parámetro 3: nombres
            ps.setString(4, f.getApellidos());            // Parámetro 4: apellidos
            ps.setString(5, f.getEstadoCivil());          // Parámetro 5: estado civil
            ps.setString(6, f.getSexo());                 // Parámetro 6: sexo
            ps.setString(7, f.getDireccion());            // Parámetro 7: dirección
            ps.setString(8, f.getTelefono());             // Parámetro 8: teléfono
            ps.setString(9, f.getFechaNacimiento());      // Parámetro 9: fecha de nacimiento
            
            // Ejecuta la consulta INSERT y retorna el número de filas afectadas
            int affected = ps.executeUpdate();
            
            // Si no se insertó ninguna fila, lanza una excepción
            if (affected == 0) throw new DataAccessException("No se pudo insertar funcionario");
            
            // Obtiene las claves generadas automáticamente (el ID del nuevo registro)
            try (ResultSet rs = ps.getGeneratedKeys()) {
                // Si hay una clave generada
                if (rs.next()) {
                    // Asigna el ID generado al objeto Funcionario
                    f.setId(rs.getInt(1));
                }
            }
            
            // Retorna el funcionario con su ID asignado
            return f;
        } catch (SQLException e) {
            // Si ocurre un error SQL, lo envuelve en una excepción personalizada
            throw new DataAccessException("Error al insertar funcionario", e);
        }
    }

    /**
     * Actualiza los datos de un funcionario existente en la base de datos.
     * @param f Objeto Funcionario con los datos actualizados (debe tener el ID)
     */
    public void update(Funcionario f) {
        // Consulta SQL para actualizar todos los campos de un funcionario específico por su ID
        String sql = "UPDATE funcionarios SET tipo_identificacion=?, numero_identificacion=?, nombres=?, apellidos=?, estado_civil=?, sexo=?, direccion=?, telefono=?, fecha_nacimiento=? WHERE id=?";
        
        // try-with-resources para gestionar automáticamente el cierre de recursos
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            // Asigna los nuevos valores a cada campo
            ps.setString(1, f.getTipoIdentificacion());   // Nuevo tipo de identificación
            ps.setString(2, f.getNumeroIdentificacion()); // Nuevo número de identificación
            ps.setString(3, f.getNombres());              // Nuevos nombres
            ps.setString(4, f.getApellidos());            // Nuevos apellidos
            ps.setString(5, f.getEstadoCivil());          // Nuevo estado civil
            ps.setString(6, f.getSexo());                 // Nuevo sexo
            ps.setString(7, f.getDireccion());            // Nueva dirección
            ps.setString(8, f.getTelefono());             // Nuevo teléfono
            ps.setString(9, f.getFechaNacimiento());      // Nueva fecha de nacimiento
            ps.setInt(10, f.getId());                     // ID del funcionario a actualizar (condición WHERE)
            
            // Ejecuta la actualización y obtiene el número de filas modificadas
            int affected = ps.executeUpdate();
            
            // Si no se actualizó ninguna fila, significa que el ID no existe
            if (affected == 0) throw new DataAccessException("No se encontró funcionario para actualizar");
        } catch (SQLException e) {
            // Captura errores SQL y los convierte en excepciones personalizadas
            throw new DataAccessException("Error al actualizar funcionario", e);
        }
    }

    /**
     * Elimina un funcionario de la base de datos por su ID.
     * @param id ID del funcionario a eliminar
     */
    public void delete(int id) {
        // Consulta SQL para eliminar el registro con el ID especificado
        String sql = "DELETE FROM funcionarios WHERE id = ?";
        
        // try-with-resources para gestionar la conexión y el statement
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            // Asigna el ID al parámetro de la consulta (reemplaza el ?)
            ps.setInt(1, id);
            
            // Ejecuta la eliminación (no validamos si se eliminó porque puede no existir)
            ps.executeUpdate();
        } catch (SQLException e) {
            // Si hay error SQL, lo envuelve en excepción personalizada
            throw new DataAccessException("Error al eliminar funcionario", e);
        }
    }

    /**
     * Busca y retorna un funcionario específico por su ID.
     * @param id ID del funcionario a buscar
     * @return Objeto Funcionario con todos sus datos, o null si no se encuentra
     */
    public Funcionario findById(int id) {
        // Consulta SQL que selecciona todos los campos de un funcionario por su ID
        String sql = "SELECT id, tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento FROM funcionarios WHERE id = ?";
        
        // Abre conexión y prepara la consulta
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            // Asigna el ID a buscar como parámetro de la consulta
            ps.setInt(1, id);
            
            // Ejecuta la consulta y obtiene los resultados
            try (ResultSet rs = ps.executeQuery()) {
                // Si hay al menos un resultado (el ID existe)
                if (rs.next()) {
                    // Crea un nuevo objeto Funcionario vacío
                    Funcionario f = new Funcionario();
                    
                    // Llena el objeto con los datos obtenidos de la base de datos
                    // rs.getInt/getString obtiene el valor de cada columna
                    f.setId(rs.getInt("id"));                                             // ID
                    f.setTipoIdentificacion(rs.getString("tipo_identificacion"));         // Tipo de ID
                    f.setNumeroIdentificacion(rs.getString("numero_identificacion"));     // Número de ID
                    f.setNombres(rs.getString("nombres"));                                // Nombres
                    f.setApellidos(rs.getString("apellidos"));                            // Apellidos
                    f.setEstadoCivil(rs.getString("estado_civil"));                       // Estado civil
                    f.setSexo(rs.getString("sexo"));                                      // Sexo
                    f.setDireccion(rs.getString("direccion"));                            // Dirección
                    f.setTelefono(rs.getString("telefono"));                              // Teléfono
                    f.setFechaNacimiento(rs.getString("fecha_nacimiento"));               // Fecha de nacimiento
                    
                    // Retorna el funcionario encontrado
                    return f;
                }
                // Si no hay resultados, retorna null
                return null;
            }
        } catch (SQLException e) {
            // Captura y convierte errores SQL en excepciones personalizadas
            throw new DataAccessException("Error al buscar funcionario por id", e);
        }
    }

    /**
     * Obtiene la lista completa de todos los funcionarios en la base de datos.
     * Solo trae los campos básicos necesarios para mostrar en la tabla.
     * @return Lista de objetos Funcionario ordenados por ID
     */
    public List<Funcionario> listAll() {
        // Consulta SQL que selecciona solo los campos necesarios para la tabla, ordenados por ID
        String sql = "SELECT id, tipo_identificacion, numero_identificacion, nombres, apellidos, fecha_nacimiento FROM funcionarios ORDER BY id";
        
        // Crea una lista vacía para almacenar los funcionarios
        List<Funcionario> list = new ArrayList<>();
        
        // Abre conexión, prepara consulta y ejecuta (todo en una línea con try-with-resources)
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            // Recorre cada fila del resultado
            while (rs.next()) {
                // Crea un nuevo objeto Funcionario para cada fila
                Funcionario f = new Funcionario();
                
                // Llena el objeto solo con los campos seleccionados en la consulta
                f.setId(rs.getInt("id"));                                         // ID del funcionario
                f.setTipoIdentificacion(rs.getString("tipo_identificacion"));     // Tipo de identificación
                f.setNumeroIdentificacion(rs.getString("numero_identificacion")); // Número de identificación
                f.setNombres(rs.getString("nombres"));                            // Nombres
                f.setApellidos(rs.getString("apellidos"));                        // Apellidos
                f.setFechaNacimiento(rs.getString("fecha_nacimiento"));           // Fecha de nacimiento
                
                // Agrega el funcionario a la lista
                list.add(f);
            }
            
            // Retorna la lista completa de funcionarios
            return list;
        } catch (SQLException e) {
            // Si hay error, lo convierte en excepción personalizada
            throw new DataAccessException("Error al listar funcionarios", e);
        }
    }
}
