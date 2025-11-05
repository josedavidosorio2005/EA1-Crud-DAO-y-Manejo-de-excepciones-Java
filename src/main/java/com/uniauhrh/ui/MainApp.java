// Declaración del paquete donde se encuentra esta clase
package com.uniauhrh.ui;

// Importación de la excepción personalizada para errores de acceso a datos
import com.uniauhrh.dao.DataAccessException;
// Importación de la clase que maneja las operaciones de base de datos para funcionarios
import com.uniauhrh.dao.FuncionarioDAO;
// Importación de la clase que gestiona la conexión y configuración de la base de datos
import com.uniauhrh.db.Database;
// Importación del modelo de datos que representa un funcionario
import com.uniauhrh.model.Funcionario;

// Importación de componentes de Swing para crear la interfaz gráfica
import javax.swing.*;
// Importación del modelo de tabla para manejar datos en la tabla
import javax.swing.table.DefaultTableModel;
// Importación de clases de AWT para layout y diseño de componentes
import java.awt.*;
// Importación de eventos de acción para responder a clicks de botones
import java.awt.event.ActionEvent;
// Importación de excepciones SQL para manejar errores de base de datos
import java.sql.SQLException;
// Importación de la interfaz List para trabajar con listas de datos
import java.util.List;

/**
 * Clase principal de la aplicación que representa la ventana de gestión de funcionarios.
 * Extiende JFrame para crear una ventana con interfaz gráfica.
 */
public class MainApp extends JFrame {
    // Objeto DAO (Data Access Object) para realizar operaciones CRUD en la base de datos
    private FuncionarioDAO dao = new FuncionarioDAO();
    // Componente visual que muestra los datos en forma de tabla
    private JTable table;
    // Modelo de datos que maneja las filas y columnas de la tabla
    private DefaultTableModel tableModel;

    /**
     * Constructor de la aplicación. Inicializa la ventana principal.
     */
    public MainApp() {
        // Establece el título que aparecerá en la barra superior de la ventana
        setTitle("Gestión de Funcionarios - IUDIGITAL Antioquia");
        // Define que al cerrar la ventana, la aplicación debe terminar completamente
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Define el tamaño de la ventana: 900 píxeles de ancho por 500 de alto
        setSize(900, 500);
        // Centra la ventana en la pantalla (null = centrar respecto a la pantalla)
        setLocationRelativeTo(null);
        // Llama al método que crea todos los componentes visuales (tabla, botones, etc.)
        initComponents();
        // Carga los datos desde la base de datos y los muestra en la tabla
        refreshTable();
    }

    /**
     * Método que inicializa y configura todos los componentes visuales de la ventana.
     */
    private void initComponents() {
        // Crea un panel principal con diseño BorderLayout (divide en zonas: norte, sur, este, oeste, centro)
        JPanel panel = new JPanel(new BorderLayout());
        
        // Crea el modelo de la tabla con las columnas especificadas y 0 filas iniciales
        // Se sobrescribe isCellEditable para que las celdas NO sean editables directamente
        tableModel = new DefaultTableModel(new Object[]{"ID","Tipo ID","Número","Nombres","Apellidos","Fecha Nac."}, 0) {
            // Este método indica que ninguna celda puede ser editada haciendo doble clic
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        // Crea la tabla visual usando el modelo de datos definido arriba
        table = new JTable(tableModel);
        // Configura que solo se pueda seleccionar una fila a la vez
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Agrega la tabla dentro de un JScrollPane (para tener barras de desplazamiento) en el centro del panel
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Crea un panel para contener los botones de acción
        JPanel buttons = new JPanel();
        
        // Crea el botón "Nuevo" con una acción que ejecuta el método onNuevo() al hacer clic
        JButton btnNuevo = new JButton(new AbstractAction("Nuevo") {
            // Método que se ejecuta cuando se presiona el botón
            public void actionPerformed(ActionEvent e) { onNuevo(); }
        });
        
        // Crea el botón "Editar" que ejecuta onEditar() cuando se presiona
        JButton btnEditar = new JButton(new AbstractAction("Editar") {
            // Método que se ejecuta cuando se presiona el botón
            public void actionPerformed(ActionEvent e) { onEditar(); }
        });
        
        // Crea el botón "Eliminar" que ejecuta onEliminar() cuando se presiona
        JButton btnEliminar = new JButton(new AbstractAction("Eliminar") {
            // Método que se ejecuta cuando se presiona el botón
            public void actionPerformed(ActionEvent e) { onEliminar(); }
        });
        
        // Crea el botón "Refrescar" que recarga los datos de la tabla desde la base de datos
        JButton btnRefrescar = new JButton(new AbstractAction("Refrescar") {
            // Método que se ejecuta cuando se presiona el botón
            public void actionPerformed(ActionEvent e) { refreshTable(); }
        });
        
        // Agrega todos los botones al panel de botones
        buttons.add(btnNuevo); buttons.add(btnEditar); buttons.add(btnEliminar); buttons.add(btnRefrescar);
        
        // Coloca el panel de botones en la parte inferior (SOUTH) del panel principal
        panel.add(buttons, BorderLayout.SOUTH);

        // Establece el panel como el contenido principal de la ventana
        setContentPane(panel);
    }

    /**
     * Método que se ejecuta cuando se presiona el botón "Nuevo".
     * Muestra un diálogo para ingresar los datos de un nuevo funcionario.
     */
    private void onNuevo() {
        // Muestra un diálogo para crear un nuevo funcionario (null indica que es nuevo, no edición)
        Funcionario f = showEditDialog(null);
        
        // Si el usuario ingresó datos y presionó OK (no canceló)
        if (f != null) {
            try {
                // Inserta el nuevo funcionario en la base de datos usando el DAO
                dao.insert(f);
                // Recarga la tabla para mostrar el nuevo funcionario
                refreshTable();
                // Muestra un mensaje de éxito al usuario
                JOptionPane.showMessageDialog(this, "Funcionario creado exitosamente");
            } catch (DataAccessException ex) {
                // Si ocurre un error, muestra el mensaje de error
                showError(ex.getMessage());
            }
        }
    }

    /**
     * Método que se ejecuta cuando se presiona el botón "Editar".
     * Permite modificar los datos del funcionario seleccionado en la tabla.
     */
    private void onEditar() {
        // Obtiene el índice de la fila seleccionada en la tabla (-1 si no hay selección)
        int row = table.getSelectedRow();
        
        // Si no hay ninguna fila seleccionada, muestra un mensaje y sale del método
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un funcionario"); return; }
        
        // Obtiene el ID del funcionario desde la columna 0 de la fila seleccionada
        Integer id = (Integer) tableModel.getValueAt(row, 0);
        
        try {
            // Busca el funcionario completo en la base de datos usando su ID
            Funcionario f = dao.findById(id);
            
            // Si no se encuentra el funcionario, muestra error y sale
            if (f == null) { showError("Funcionario no encontrado"); return; }
            
            // Muestra el diálogo de edición con los datos actuales del funcionario
            Funcionario edited = showEditDialog(f);
            
            // Si el usuario modificó datos y presionó OK
            if (edited != null) {
                // Actualiza el funcionario en la base de datos
                dao.update(edited);
                // Recarga la tabla para mostrar los cambios
                refreshTable();
                // Muestra mensaje de éxito
                JOptionPane.showMessageDialog(this, "Funcionario actualizado exitosamente");
            }
        } catch (DataAccessException ex) {
            // Si hay error de base de datos, muestra el mensaje
            showError(ex.getMessage());
        }
    }

    /**
     * Método que se ejecuta cuando se presiona el botón "Eliminar".
     * Elimina el funcionario seleccionado después de confirmar la acción.
     */
    private void onEliminar() {
        // Obtiene el índice de la fila seleccionada en la tabla
        int row = table.getSelectedRow();
        
        // Si no hay selección, muestra mensaje y sale
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un funcionario"); return; }
        
        // Obtiene el ID del funcionario desde la primera columna de la fila seleccionada
        Integer id = (Integer) tableModel.getValueAt(row, 0);
        
        // Muestra un diálogo de confirmación con opciones Sí/No
        int opt = JOptionPane.showConfirmDialog(this, "¿Confirmar eliminación del funcionario?", "Eliminar", JOptionPane.YES_NO_OPTION);
        
        // Si el usuario presionó "Sí"
        if (opt == JOptionPane.YES_OPTION) {
            try { 
                // Elimina el funcionario de la base de datos usando su ID
                dao.delete(id); 
                // Recarga la tabla para reflejar la eliminación
                refreshTable(); 
                // Muestra mensaje de éxito
                JOptionPane.showMessageDialog(this, "Funcionario eliminado exitosamente");
            } catch (DataAccessException ex) { 
                // Si hay error, muestra el mensaje
                showError(ex.getMessage()); 
            }
        }
    }

    /**
     * Muestra un diálogo para crear o editar un funcionario.
     * @param f Funcionario a editar, o null si se está creando uno nuevo
     * @return El funcionario con los datos ingresados, o null si se canceló
     */
    private Funcionario showEditDialog(Funcionario f) {
        // Crea campos de texto para cada dato del funcionario
        JTextField tipo = new JTextField();
        JTextField numero = new JTextField();
        JTextField nombres = new JTextField();
        JTextField apellidos = new JTextField();
        JTextField estadoCivil = new JTextField();
        JTextField sexo = new JTextField();
        JTextField direccion = new JTextField();
        JTextField telefono = new JTextField();
        JTextField fecha = new JTextField();
        
        // Si se está editando (f no es null), llena los campos con los datos actuales
        if (f != null) {
            tipo.setText(f.getTipoIdentificacion());
            numero.setText(f.getNumeroIdentificacion());
            nombres.setText(f.getNombres());
            apellidos.setText(f.getApellidos());
            estadoCivil.setText(f.getEstadoCivil());
            sexo.setText(f.getSexo());
            direccion.setText(f.getDireccion());
            telefono.setText(f.getTelefono());
            fecha.setText(f.getFechaNacimiento());
        }
        
        // Crea un panel con diseño de cuadrícula (grid) de 2 columnas con espacio de 5px entre elementos
        JPanel p = new JPanel(new GridLayout(0,2, 5, 5));
        
        // Agrega etiquetas y campos de texto al panel en pares (etiqueta - campo)
        p.add(new JLabel("Tipo ID:")); p.add(tipo);
        p.add(new JLabel("Número ID:")); p.add(numero);
        p.add(new JLabel("Nombres:")); p.add(nombres);
        p.add(new JLabel("Apellidos:")); p.add(apellidos);
        p.add(new JLabel("Estado Civil:")); p.add(estadoCivil);
        p.add(new JLabel("Sexo (M/F):")); p.add(sexo);
        p.add(new JLabel("Dirección:")); p.add(direccion);
        p.add(new JLabel("Teléfono:")); p.add(telefono);
        p.add(new JLabel("Fecha Nac. (yyyy-MM-dd):")); p.add(fecha);

        // Muestra el diálogo con botones OK y Cancelar. El título cambia según si es nuevo o edición
        int res = JOptionPane.showConfirmDialog(this, p, f==null?"Nuevo funcionario":"Editar funcionario", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        // Si el usuario presionó OK
        if (res == JOptionPane.OK_OPTION) {
            // Valida que los campos obligatorios no estén vacíos
            if (numero.getText().trim().isEmpty() || nombres.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Número de identificación y nombres son obligatorios");
                return null; // Retorna null indicando que no se completó la operación
            }
            
            // Si es nuevo, crea un objeto Funcionario nuevo; si es edición, usa el existente
            Funcionario out = f==null ? new Funcionario() : f;
            
            // Asigna todos los valores de los campos al objeto Funcionario
            out.setTipoIdentificacion(tipo.getText());
            out.setNumeroIdentificacion(numero.getText());
            out.setNombres(nombres.getText());
            out.setApellidos(apellidos.getText());
            out.setEstadoCivil(estadoCivil.getText());
            out.setSexo(sexo.getText());
            out.setDireccion(direccion.getText());
            out.setTelefono(telefono.getText());
            out.setFechaNacimiento(fecha.getText());
            
            // Retorna el funcionario con los datos ingresados
            return out;
        }
        
        // Si se presionó Cancelar, retorna null
        return null;
    }

    /**
     * Recarga todos los datos de la tabla desde la base de datos.
     * Se ejecuta al iniciar la app y después de cada operación (crear, editar, eliminar).
     */
    private void refreshTable() {
        try {
            // Obtiene la lista completa de funcionarios desde la base de datos
            List<Funcionario> list = dao.listAll();
            
            // Elimina todas las filas actuales de la tabla (limpia la tabla)
            tableModel.setRowCount(0);
            
            // Recorre cada funcionario en la lista
            for (Funcionario f : list) {
                // Agrega una nueva fila a la tabla con los datos del funcionario
                tableModel.addRow(new Object[]{f.getId(), f.getTipoIdentificacion(), f.getNumeroIdentificacion(), f.getNombres(), f.getApellidos(), f.getFechaNacimiento()});
            }
        } catch (DataAccessException ex) {
            // Si hay error al acceder a la base de datos, muestra el mensaje
            showError(ex.getMessage());
        }
    }

    /**
     * Muestra un mensaje de error en un diálogo.
     * @param msg Mensaje de error a mostrar
     */
    private void showError(String msg) {
        // Muestra un diálogo con icono de error y el mensaje proporcionado
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Método principal que se ejecuta al iniciar la aplicación.
     * @param args Argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        try {
            // Inicializa la base de datos (crea el archivo y las tablas si no existen)
            Database.initDatabase();
        } catch (SQLException e) {
            // Si falla la inicialización de la BD, muestra error y termina la aplicación
            JOptionPane.showMessageDialog(null, "Error inicializando BD: " + e.getMessage(), "Error Fatal", JOptionPane.ERROR_MESSAGE);
            System.exit(1); // Termina la aplicación con código de error
        }
        
        // Ejecuta la creación de la ventana en el hilo de eventos de Swing (thread seguro para UI)
        // Lambda que crea una instancia de MainApp y la hace visible
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}
