// Declaración del paquete de utilidades de base de datos
package com.uniauhrh.db;

// Importación de clases para lectura de archivos
import java.io.BufferedReader;     // Lector eficiente de archivos de texto
import java.io.File;               // Representa archivos y directorios
import java.io.FileReader;         // Lector de archivos
import java.io.IOException;        // Excepciones de entrada/salida

// Importación de clases para manejo moderno de archivos y rutas
import java.nio.file.Files;        // Utilidades para operaciones con archivos
import java.nio.file.Path;         // Representa una ruta de archivo o directorio
import java.nio.file.Paths;        // Crea objetos Path

// Importación de clases JDBC para conexión a base de datos
import java.sql.Connection;        // Representa una conexión a la base de datos
import java.sql.DriverManager;     // Administrador de drivers JDBC
import java.sql.SQLException;      // Excepciones relacionadas con SQL
import java.sql.Statement;         // Para ejecutar sentencias SQL

/**
 * Clase de utilidad para gestionar la conexión e inicialización de la base de datos SQLite.
 * Contiene métodos estáticos para obtener conexiones y crear la base de datos inicial.
 */
public class Database {
    // Nombre del directorio donde se guardará el archivo de base de datos
    private static final String DB_DIR = "data";
    
    // Ruta completa del archivo de base de datos (por ejemplo: data/uniaurh.db)
    private static final String DB_FILE = DB_DIR + File.separator + "uniaurh.db";
    
    // URL de conexión JDBC para SQLite (formato: jdbc:sqlite:ruta_del_archivo)
    private static final String URL = "jdbc:sqlite:" + DB_FILE;

    /**
     * Obtiene una nueva conexión a la base de datos SQLite.
     * @return Objeto Connection para ejecutar operaciones en la base de datos
     * @throws SQLException Si no se puede establecer la conexión
     */
    public static Connection getConnection() throws SQLException {
        // Crea y retorna una conexión usando el driver JDBC de SQLite
        return DriverManager.getConnection(URL);
    }

    /**
     * Inicializa la base de datos si no existe.
     * Crea el directorio, el archivo de base de datos y ejecuta los scripts SQL de inicialización.
     * @throws SQLException Si hay error al crear o inicializar la base de datos
     */
    public static void initDatabase() throws SQLException {
        try {
            // Obtiene la ruta del archivo de base de datos como objeto Path
            Path dbPath = Paths.get(DB_FILE);
            
            // Verifica si el archivo de base de datos NO existe
            if (Files.notExists(dbPath)) {
                // Crea el directorio "data" y todos los directorios padres necesarios
                Files.createDirectories(Paths.get(DB_DIR));
                
                // Abre una conexión para crear las tablas
                try (Connection conn = getConnection()) {
                    // Desactiva el auto-commit para ejecutar múltiples comandos como una transacción
                    conn.setAutoCommit(false);
                    
                    // Ejecuta el script que crea la estructura de las tablas (schema.sql)
                    runSqlFileIfExists(conn, "sql/schema.sql");
                    
                    // Ejecuta el script que inserta datos iniciales si existe (seed.sql)
                    runSqlFileIfExists(conn, "sql/seed.sql");
                    
                    // Confirma todos los cambios (hace permanentes las operaciones)
                    conn.commit();
                } catch (IOException e) {
                    // Si hay error leyendo los archivos SQL, lanza excepción
                    throw new SQLException("No se pudo inicializar la base de datos: " + e.getMessage(), e);
                }
            }
        } catch (IOException e) {
            // Si hay error creando el directorio, lanza excepción SQL
            throw new SQLException("Error creando carpeta de datos: " + e.getMessage(), e);
        }
    }

    /**
     * Ejecuta un archivo SQL si existe.
     * Lee el archivo, lo divide en sentencias individuales y las ejecuta.
     * @param conn Conexión activa a la base de datos
     * @param relativePath Ruta relativa del archivo SQL a ejecutar
     * @throws IOException Si hay error leyendo el archivo
     * @throws SQLException Si hay error ejecutando las sentencias SQL
     */
    private static void runSqlFileIfExists(Connection conn, String relativePath) throws IOException, SQLException {
        // Convierte la ruta relativa en un objeto Path
        Path path = Paths.get(relativePath);
        
        // Solo procede si el archivo existe
        if (Files.exists(path)) {
            // StringBuilder para construir el contenido completo del archivo
            StringBuilder sb = new StringBuilder();
            
            // Lee el archivo línea por línea
            try (BufferedReader br = new BufferedReader(new FileReader(path.toFile()))) {
                String line;
                // Lee cada línea hasta el final del archivo
                while ((line = br.readLine()) != null) {
                    // Agrega la línea al StringBuilder con un salto de línea
                    sb.append(line).append(System.lineSeparator());
                }
            }
            
            // Divide el contenido en sentencias individuales usando ; como separador
            // La expresión regular busca punto y coma seguido de espacios y salto de línea
            String[] statements = sb.toString().split(";\\s*(?=\\n|$)");
            
            // Crea un Statement para ejecutar comandos SQL
            try (Statement st = conn.createStatement()) {
                // Recorre cada sentencia SQL
                for (String s : statements) {
                    // Elimina espacios en blanco al inicio y final
                    String sql = s.trim();
                    
                    // Ignora sentencias vacías o comentarios (líneas que empiezan con --)
                    if (sql.isEmpty() || sql.startsWith("--")) continue;
                    
                    // Ejecuta la sentencia SQL
                    st.execute(sql);
                }
            }
        }
    }
}
