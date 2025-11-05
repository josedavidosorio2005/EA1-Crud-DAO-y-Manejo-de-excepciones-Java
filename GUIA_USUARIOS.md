# 👥 Guía para Usuarios Nuevos: Usar el Proyecto en Tu Equipo

Esta guía es para personas que quieren **usar** el proyecto en su computadora (no para quien lo desarrolló).

---

## 📥 Requisito: Instalar Java 21

### Windows

1. **Descargar Java 21:**
   - Ve a: https://adoptium.net/temurin/releases/?version=21
   - Selecciona:
     - **Operating System:** Windows
     - **Architecture:** x64
     - **Package Type:** JDK
     - **Version:** 21 (LTS)
   - Click en el botón de descarga (archivo `.msi`)

2. **Instalar:**
   - Ejecuta el archivo descargado
   - Durante la instalación, ASEGÚRATE de marcar:
     - ✅ **Set JAVA_HOME variable**
     - ✅ **Add to PATH**
   - Click en "Next" hasta finalizar

3. **Verificar:**
   - Abre PowerShell (busca "PowerShell" en el menú inicio)
   - Escribe: `java -version`
   - Debes ver algo como: `openjdk version "21.0.x"`
   
   ✅ **Si ves la versión 21, ¡listo!**
   
   ❌ **Si dice "comando no reconocido":**
   - Reinicia tu computadora
   - Vuelve a abrir PowerShell y prueba de nuevo

### macOS

```bash
# Opción 1: Con Homebrew (recomendado)
brew install openjdk@21

# Configurar
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 21)' >> ~/.zshrc
source ~/.zshrc

# Verificar
java -version
```

### Linux (Ubuntu/Debian)

```bash
# Instalar
sudo apt update
sudo apt install openjdk-21-jdk

# Verificar
java -version
```

---

## 📦 Opción 1: Solo Ejecutar (Sin Código Fuente)

Si solo quieres **usar la aplicación** sin ver el código:

### Pasos:

1. **Pide al desarrollador el archivo:**
   - Archivo: `uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar`
   - Tamaño: ~2-3 MB

2. **Guarda el archivo en una carpeta** (ejemplo: `C:\MisAplicaciones`)

3. **Abre PowerShell en esa carpeta:**
   - Shift + Click derecho en la carpeta
   - Selecciona "Abrir ventana de PowerShell aquí"

4. **Ejecuta:**
   ```powershell
   java -jar uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
   ```

5. **¡La aplicación se abrirá!** 🎉

**Nota:** Cada vez que ejecutes la aplicación, se creará una carpeta `data/` con tu propia base de datos.

---

## 💻 Opción 2: Clonar y Compilar (Con Código Fuente)

Si quieres **ver el código** y compilarlo tú mismo:

### Paso 1: Instalar Git

#### Windows
1. Descarga: https://git-scm.com/download/win
2. Ejecuta el instalador
3. Deja todas las opciones por defecto
4. Click en "Next" hasta finalizar

#### macOS
```bash
brew install git
```

#### Linux
```bash
sudo apt install git
```

### Paso 2: Clonar el Proyecto

1. **Obtén la URL del repositorio** del desarrollador:
   ```
   https://github.com/USUARIO/uniauhrh-app.git
   ```

2. **Abre PowerShell/Terminal** en la carpeta donde quieres guardar el proyecto

3. **Clona el repositorio:**
   ```bash
   git clone https://github.com/USUARIO/uniauhrh-app.git
   cd uniauhrh-app
   ```

### Paso 3: Compilar

#### Windows (PowerShell)
```powershell
# Compilar
.\mvnw.cmd clean package

# Espera a que termine (puede tomar 1-2 minutos la primera vez)
# Verás: "BUILD SUCCESS"
```

#### macOS / Linux
```bash
# Dar permisos
chmod +x mvnw

# Compilar
./mvnw clean package
```

### Paso 4: Ejecutar

```powershell
# Windows
java -jar target\uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar

# macOS / Linux
java -jar target/uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## 🎯 Uso de la Aplicación

### Pantalla Principal

```
┌─────────────────────────────────────────────────────────┐
│  Gestión de Funcionarios - IUDIGITAL Antioquia         │
├─────────────────────────────────────────────────────────┤
│  ID │ Tipo ID │ Número    │ Nombres   │ Apellidos     │
│  1  │ CC      │ 12345678  │ Juan      │ Pérez         │
│  2  │ CC      │ 87654321  │ María     │ García        │
├─────────────────────────────────────────────────────────┤
│  [Nuevo]  [Editar]  [Eliminar]  [Refrescar]           │
└─────────────────────────────────────────────────────────┘
```

### Funcionalidades:

1. **Nuevo** - Crear un nuevo funcionario
   - Click en "Nuevo"
   - Llena los campos obligatorios (Número ID y Nombres)
   - Click en "OK"

2. **Editar** - Modificar un funcionario existente
   - Selecciona una fila en la tabla
   - Click en "Editar"
   - Modifica los datos
   - Click en "OK"

3. **Eliminar** - Borrar un funcionario
   - Selecciona una fila en la tabla
   - Click en "Eliminar"
   - Confirma la eliminación

4. **Refrescar** - Recargar datos desde la base de datos
   - Click en "Refrescar"

---

## 📁 Archivos Importantes

Después de ejecutar la aplicación, verás estas carpetas:

```
uniauhrh-app/
├── data/              ← Tu base de datos (NO compartas esta carpeta)
│   └── uniaurh.db    ← Aquí se guardan todos los datos
├── target/            ← Archivos compilados
│   └── ...JAR...     ← Archivo ejecutable
└── ...otros archivos del proyecto...
```

**Importante:**
- ✅ La carpeta `data/` es **TUYA** y **LOCAL**
- ✅ Cada usuario tiene su propia base de datos
- ❌ NO compartas tu carpeta `data/` (contiene tus datos personales)

---

## ❓ Preguntas Frecuentes

### ¿Necesito instalar una base de datos?
❌ **No.** La aplicación usa SQLite que se incluye automáticamente.

### ¿Necesito instalar Maven?
❌ **No.** El proyecto incluye Maven Wrapper (`mvnw`).

### ¿Puedo usar Java 17 o Java 11?
❌ **No.** Este proyecto requiere Java 21 específicamente.

### ¿Dónde se guardan mis datos?
📁 En la carpeta `data/uniaurh.db` dentro del proyecto.

### ¿Puedo usar la aplicación sin internet?
✅ **Sí.** Solo necesitas internet para clonar el proyecto. Después funciona offline.

### ¿Mis datos están seguros?
✅ **Sí.** Todos los datos se guardan localmente en tu computadora.

### ¿Cómo hago una copia de seguridad?
📋 Copia el archivo `data/uniaurh.db` a otra ubicación segura.

### ¿Puedo tener la aplicación en dos computadoras?
✅ **Sí.** Clona el proyecto en ambas. Cada una tendrá su propia base de datos.

### ¿Cómo actualizo si el desarrollador hace cambios?
```bash
# Ve a la carpeta del proyecto
cd uniauhrh-app

# Descarga cambios
git pull

# Recompila
.\mvnw.cmd clean package  # Windows
./mvnw clean package      # macOS/Linux

# Ejecuta
java -jar target/...jar-with-dependencies.jar
```

---

## 🐛 Problemas Comunes

### "java no se reconoce como comando"

**Solución:**
1. Verifica que instalaste Java 21
2. Reinicia tu computadora
3. Abre una nueva ventana de PowerShell
4. Prueba: `java -version`

Si persiste, configura manualmente:
```powershell
# Windows - Busca donde instalaste Java (ejemplo)
$env:JAVA_HOME="C:\Program Files\Eclipse Adoptium\jdk-21.0.x"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
```

### "BUILD FAILURE" al compilar

**Posibles causas:**
1. No tienes Java 21 → Instala Java 21
2. No tienes internet → Conéctate (necesario la primera vez)
3. Carpeta corrupta → Clona de nuevo el proyecto

### La aplicación no abre

**Verifica:**
1. Estás usando el JAR correcto: `...-jar-with-dependencies.jar`
2. Estás en la carpeta correcta: `cd uniauhrh-app`
3. El archivo existe: `ls target\*.jar` (Windows) o `ls target/*.jar` (Linux/macOS)

### "Error inicializando BD"

**Causa:** No hay permisos para crear la carpeta `data/`

**Solución:**
1. Ejecuta la aplicación desde una carpeta donde tengas permisos de escritura
2. En Windows: evita `C:\Program Files\`
3. Usa carpetas como: `C:\Users\TuUsuario\Documentos\`

---

## 📞 ¿Necesitas Ayuda?

1. **Revisa este documento completo**
2. **Lee el archivo README.md** del proyecto
3. **Pregunta al desarrollador** del proyecto
4. **Abre un Issue en GitHub** (si el repositorio es público)

---

## ✅ Checklist de Verificación

Antes de preguntar por ayuda, verifica:

- [ ] Instalé Java 21 correctamente
- [ ] `java -version` muestra versión 21.x.x
- [ ] Cloné el proyecto completo
- [ ] Estoy en la carpeta correcta del proyecto
- [ ] Compilé el proyecto sin errores
- [ ] Existe el archivo JAR en `target/`
- [ ] Estoy usando el JAR con dependencias
- [ ] Ejecuto desde PowerShell/Terminal (no doble click)

---

**¡Disfruta usando la aplicación! 🚀**

Si tienes sugerencias para mejorar esta guía, compártelas con el desarrollador.
