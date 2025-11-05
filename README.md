# Sistema de Gestión de Funcionarios - IUDIGITAL Antioquia 🏢

Sistema de gestión de recursos humanos desarrollado en **Java 21** con interfaz gráfica Swing y base de datos SQLite. Proyecto de desarrollo de software seguro para la Institución Universitaria Digital de Antioquia.

## 📋 Requisitos del Sistema

### Software Necesario
- **Java 21 (LTS)** o superior - [Descargar aquí](https://adoptium.net/temurin/releases/?version=21)
- **Maven 3.8+** (incluido en el proyecto con Maven Wrapper)
- **Git** (para clonar el repositorio)

### Sistemas Operativos Soportados
- ✅ Windows 10/11
- ✅ macOS 10.14+
- ✅ Linux (Ubuntu 20.04+, Fedora, etc.)

## 🚀 Guía de Instalación para Nuevos Usuarios

### Paso 1: Instalar Java 21

#### Windows
1. Descargar Java 21 de [Adoptium](https://adoptium.net/temurin/releases/?version=21)
2. Ejecutar el instalador `.msi`
3. Durante la instalación, marcar:
   - ✅ Set JAVA_HOME variable
   - ✅ Add to PATH
4. Verificar instalación abriendo PowerShell:
```powershell
java -version
# Debe mostrar: openjdk version "21.x.x"
```

#### macOS
```bash
# Usando Homebrew
brew install openjdk@21

# Configurar JAVA_HOME
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 21)' >> ~/.zshrc
source ~/.zshrc

# Verificar
java -version
```

#### Linux (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install openjdk-21-jdk

# Verificar
java -version
```

### Paso 2: Clonar el Proyecto desde GitHub

```bash
# Clonar el repositorio
git clone https://github.com/TU_USUARIO/uniauhrh-app.git

# Entrar a la carpeta del proyecto
cd uniauhrh-app
```

### Paso 3: Compilar el Proyecto

#### Windows (PowerShell)
```powershell
# Compilar usando Maven Wrapper (no requiere Maven instalado)
.\mvnw.cmd clean package
```

#### macOS / Linux
```bash
# Dar permisos de ejecución
chmod +x mvnw

# Compilar
./mvnw clean package
```

### Paso 4: Ejecutar la Aplicación

```bash
# Windows
java -jar target\uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar

# macOS / Linux
java -jar target/uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## 🎯 Motor de Base de Datos

**Seleccionado:** SQLite (archivo local `data/uniaurh.db`)

**Justificación:** SQLite permite ejecutar y probar la aplicación sin necesidad de instalar y configurar un servidor de base de datos externo (MySQL, PostgreSQL, etc.). Esto facilita la portabilidad del proyecto. La aplicación usa JDBC con PreparedStatements para prevenir inyecciones SQL.

## Contenido del Proyecto

- **`sql/schema.sql`** - Script del esquema relacional (tablas: `funcionarios`, `educacion`, `grupo_familiar` con claves foráneas).
- **`sql/seed.sql`** - Script con datos de ejemplo para inicializar la BD.
- **`pom.xml`** - Proyecto Maven con dependencia `sqlite-jdbc`.
- **`src/main/java/com/uniauhrh/`** - Código fuente Java:
  - **`model/`** - Clases modelo (Funcionario, Educacion, GrupoFamiliar)
  - **`dao/`** - Patrón DAO con FuncionarioDAO y DataAccessException
  - **`db/`** - Utilidad de conexión e inicialización de BD
  - **`ui/`** - Interfaz gráfica Swing (MainApp)

## Modelo Relacional

### Tabla: funcionarios
- id (PK)
- tipo_identificacion
- numero_identificacion (UNIQUE)
- nombres
- apellidos
- estado_civil
- sexo
- direccion
- telefono
- fecha_nacimiento

### Tabla: educacion
- id (PK)
- funcionario_id (FK → funcionarios)
- universidad
- nivel_estudio
- titulo

### Tabla: grupo_familiar
- id (PK)
- funcionario_id (FK → funcionarios)
- nombre
- parentesco
- sexo
- fecha_nacimiento

**Relaciones:** ON DELETE CASCADE para mantener integridad referencial.

## Cómo Ejecutar

### Opción 1: Usando Maven Wrapper (sin instalación de Maven)

```powershell
# Compilar el proyecto
.\mvnw.cmd clean package

# Ejecutar la aplicación
java -jar target\uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

### Opción 2: Con Maven instalado

```powershell
# Compilar
mvn clean package

# Ejecutar
java -jar target\uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

### Opción 3: Desde un IDE (IntelliJ IDEA, Eclipse, NetBeans)

1. Importar el proyecto como proyecto Maven
2. Ejecutar la clase `com.uniauhrh.ui.MainApp`

## Funcionalidades

La aplicación incluye un CRUD completo para la tabla `funcionarios`:

- **Crear** - Agregar nuevos funcionarios
- **Leer** - Listar todos los funcionarios en una tabla
- **Actualizar** - Editar datos de funcionarios existentes
- **Eliminar** - Borrar funcionarios (elimina en cascada educación y grupo familiar)

Al iniciar por primera vez, la aplicación crea automáticamente:
- Carpeta `data/`
- Base de datos `uniaurh.db`
- Esquema completo desde `sql/schema.sql`
- Datos de ejemplo desde `sql/seed.sql`

## Seguridad y Buenas Prácticas

✅ **PreparedStatement:** Todas las consultas SQL usan PreparedStatement para prevenir inyecciones SQL.

✅ **Manejo de Excepciones:** Se usa `DataAccessException` personalizada para centralizar el manejo de errores de acceso a datos.

✅ **Validación:** La UI valida campos obligatorios antes de insertar/actualizar.

✅ **Integridad Referencial:** Claves foráneas con `ON DELETE CASCADE` aseguran consistencia.

✅ **Patrón DAO:** Separación clara entre lógica de acceso a datos y presentación.

✅ **Cierre de Recursos:** Se usa try-with-resources para cerrar automáticamente conexiones, statements y resultsets.

## 🔧 Tecnologías Utilizadas

- **Java 21 (LTS)** - Lenguaje de programación
- **Maven 3.13.0** - Gestión de dependencias y construcción
- **SQLite 3.47.0** - Base de datos embebida
- **JDBC** - API de conectividad con bases de datos
- **Java Swing** - Framework de interfaz gráfica
- **Maven Wrapper** - Permite compilar sin instalar Maven

## 🐛 Solución de Problemas Comunes

### Error: "invalid target release: 21"
**Causa:** Maven está usando una versión de Java anterior a 21.

**Solución Windows:**
```powershell
# Verificar versión actual
java -version

# Si es menor a 21, configurar JAVA_HOME temporalmente
$env:JAVA_HOME="C:\Program Files\Eclipse Adoptium\jdk-21.x.x"
.\mvnw.cmd clean package
```

**Solución macOS/Linux:**
```bash
# Configurar JAVA_HOME
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home
./mvnw clean package
```

### Error: "UnsupportedClassVersionError: class file version 65.0"
**Causa:** Intentas ejecutar con Java 17 o inferior cuando fue compilado con Java 21.

**Solución:** Asegúrate de usar Java 21:
```bash
java -version  # Debe mostrar versión 21.x.x
```

### Error: "Could not find or load main class"
**Solución:**
1. Asegúrate de usar el JAR con dependencias:
```bash
java -jar target/uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```
2. Si persiste, recompila:
```bash
.\mvnw.cmd clean package  # Windows
./mvnw clean package      # macOS/Linux
```

### La aplicación no guarda datos
**Causa:** Problemas de permisos en la carpeta `data/`.

**Solución:**
- Verifica que tienes permisos de escritura en la carpeta del proyecto
- En Linux/macOS: `chmod 755 data/` (si la carpeta existe)
- Ejecuta la aplicación desde la carpeta raíz del proyecto

## 📤 Publicar en GitHub

### 1. Crear archivo .gitignore

El proyecto ya incluye un `.gitignore` con estas exclusiones:
- `target/` - Archivos compilados
- `data/` - Base de datos local (cada usuario tendrá la suya)
- `*.class` - Archivos compilados
- `.DS_Store` - Archivos del sistema macOS
- `.vscode/` - Configuración del editor
- `*.iml` - Archivos de IntelliJ IDEA

### 2. Inicializar Git (primera vez)

```bash
# Inicializar repositorio Git
git init

# Añadir todos los archivos
git add .

# Crear primer commit
git commit -m "Initial commit: Sistema de gestión de funcionarios con Java 21"
```

### 3. Crear Repositorio en GitHub

1. Ve a https://github.com/new
2. Nombre del repositorio: `uniauhrh-app`
3. Descripción: "Sistema de gestión de funcionarios - IUDIGITAL Antioquia"
4. Selecciona: **Público** o **Privado**
5. **NO** marques "Initialize with README" (ya tienes uno)
6. Click en **Create repository**

### 4. Subir Código a GitHub

```bash
# Añadir repositorio remoto (reemplaza TU_USUARIO)
git remote add origin https://github.com/TU_USUARIO/uniauhrh-app.git

# Renombrar rama a main
git branch -M main

# Subir código
git push -u origin main
```

### 5. Verificar
Ve a tu repositorio en GitHub y verifica que todos los archivos se subieron correctamente.

## 👥 Clonar y Usar en Otro Equipo

### Para que otra persona use tu proyecto:

**1. Compartir el repositorio:**
   - Dale la URL de tu repositorio: `https://github.com/TU_USUARIO/uniauhrh-app`

**2. El nuevo usuario debe:**

```bash
# Clonar
git clone https://github.com/TU_USUARIO/uniauhrh-app.git
cd uniauhrh-app

# Instalar Java 21 (ver sección de instalación arriba)

# Compilar
.\mvnw.cmd clean package    # Windows
./mvnw clean package        # macOS/Linux

# Ejecutar
java -jar target/uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

**3. Ventajas:**
- ✅ No necesita instalar Maven (usa Maven Wrapper)
- ✅ La base de datos se crea automáticamente
- ✅ Solo necesita Java 21 instalado
- ✅ Funciona en cualquier sistema operativo

## 📦 Distribución del JAR Ejecutable

Si quieres compartir solo el archivo ejecutable (sin código fuente):

1. **Compilar:**
```bash
.\mvnw.cmd clean package
```

2. **Compartir el archivo:**
   - Ubicación: `target/uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar`
   - Tamaño: ~2-3 MB

3. **El usuario final solo necesita:**
   - Java 21 instalado
   - Ejecutar: `java -jar uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar`

## 🤝 Contribuir al Proyecto

Si quieres que otros contribuyan:

1. **Hacer un fork** del repositorio en GitHub
2. **Clonar** tu fork:
```bash
git clone https://github.com/TU_USUARIO/uniauhrh-app.git
cd uniauhrh-app
```

3. **Crear una rama** para tu cambio:
```bash
git checkout -b feature/nueva-funcionalidad
```

4. **Hacer cambios y commit:**
```bash
git add .
git commit -m "Agrega nueva funcionalidad XYZ"
```

5. **Subir cambios:**
```bash
git push origin feature/nueva-funcionalidad
```

6. **Crear Pull Request** en GitHub

## Estructura del Código

```
kjhg/
├── .mvn/wrapper/          # Maven Wrapper
├── sql/
│   ├── schema.sql         # Esquema de BD
│   └── seed.sql           # Datos iniciales
├── src/main/java/com/uniauhrh/
│   ├── dao/
│   │   ├── DataAccessException.java
│   │   └── FuncionarioDAO.java
│   ├── db/
│   │   └── Database.java
│   ├── model/
│   │   ├── Educacion.java
│   │   ├── Funcionario.java
│   │   └── GrupoFamiliar.java
│   └── ui/
│       └── MainApp.java
├── mvnw                   # Maven Wrapper (Unix)
├── mvnw.cmd               # Maven Wrapper (Windows)
├── pom.xml                # Configuración Maven
└── README.md              # Este archivo
```

## Pruebas Manuales Sugeridas

1. **Crear funcionario:** Abrir la app → Nuevo → Llenar datos → OK → Verificar en tabla
2. **Editar funcionario:** Seleccionar fila → Editar → Cambiar datos → OK → Verificar cambios
3. **Eliminar funcionario:** Seleccionar fila → Eliminar → Confirmar → Verificar eliminación
4. **Refrescar:** Click en Refrescar para recargar datos desde BD
5. **Validación:** Intentar crear sin número/nombres → Debe mostrar error
6. **Base de datos:** Verificar que se crea `data/uniaurh.db` al iniciar

## 📞 Soporte y Contacto

Para reportar problemas o hacer preguntas:
- Abre un **Issue** en GitHub
- Describe el problema detalladamente
- Incluye tu sistema operativo y versión de Java

## 📄 Licencia

Este proyecto es de uso educativo para IUDIGITAL Antioquia.

## 👨‍💻 Autor

Actividad de Desarrollo de Software Seguro - Institución Universitaria Digital de Antioquia

---

## ✅ Checklist para Verificar que Todo Funciona

Antes de compartir tu proyecto, verifica:

- [ ] Java 21 instalado y verificado con `java -version`
- [ ] El proyecto compila sin errores: `.\mvnw.cmd clean package`
- [ ] La aplicación ejecuta correctamente
- [ ] Se crea la carpeta `data/` automáticamente
- [ ] Se pueden crear, editar y eliminar funcionarios
- [ ] El archivo `.gitignore` está presente
- [ ] README actualizado con tu usuario de GitHub
- [ ] Código completamente comentado
- [ ] Repositorio en GitHub funcionando
- [ ] Otros pueden clonar y ejecutar tu proyecto

## 🎓 Recursos Adicionales

- [Documentación de Java 21](https://docs.oracle.com/en/java/javase/21/)
- [Guía de Maven](https://maven.apache.org/guides/)
- [Tutorial de SQLite](https://www.sqlitetutorial.net/)
- [Guía de Git y GitHub](https://docs.github.com/es)

---

**¡Proyecto listo para compartir! 🚀**

Cualquier persona con Java 21 puede clonar este repositorio y ejecutar la aplicación sin configuraciones adicionales.
