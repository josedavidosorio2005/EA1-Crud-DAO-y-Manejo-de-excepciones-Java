-- Esquema relacional para gestión de funcionarios
PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS funcionarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    tipo_identificacion TEXT NOT NULL,
    numero_identificacion TEXT NOT NULL UNIQUE,
    nombres TEXT NOT NULL,
    apellidos TEXT NOT NULL,
    estado_civil TEXT,
    sexo TEXT,
    direccion TEXT,
    telefono TEXT,
    fecha_nacimiento TEXT -- ISO (yyyy-MM-dd)
);

CREATE TABLE IF NOT EXISTS educacion (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    funcionario_id INTEGER NOT NULL,
    universidad TEXT NOT NULL,
    nivel_estudio TEXT,
    titulo TEXT,
    FOREIGN KEY(funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS grupo_familiar (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    funcionario_id INTEGER NOT NULL,
    nombre TEXT NOT NULL,
    parentesco TEXT,
    sexo TEXT,
    fecha_nacimiento TEXT,
    FOREIGN KEY(funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE
);
