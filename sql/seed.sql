-- Datos de ejemplo para la base de datos
INSERT INTO funcionarios(tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento)
VALUES
('C.C.', '12345678', 'Carlos', 'Pérez', 'Soltero', 'M', 'Cra 1 # 2-3', '3001234567', '1985-04-12'),
('C.C.', '87654321', 'María', 'González', 'Casado', 'F', 'Cl 10 # 5-6', '3007654321', '1990-09-30');

-- Educación
INSERT INTO educacion(funcionario_id, universidad, nivel_estudio, titulo)
VALUES
(1, 'Universidad de Antioquia', 'Profesional', 'Ingeniería de Sistemas'),
(2, 'Universidad Nacional', 'Maestría', 'Maestría en Administración');

-- Grupo familiar
INSERT INTO grupo_familiar(funcionario_id, nombre, parentesco, sexo, fecha_nacimiento)
VALUES
(1, 'Ana Pérez', 'Hija', 'F', '2010-06-01'),
(1, 'Laura Pérez', 'Esposa', 'F', '1986-01-15');
