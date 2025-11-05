# 📋 Guía Rápida de Comandos

## Para el Usuario que Desarrolla el Proyecto

### Primera vez - Configurar Git
```bash
# Configurar tu identidad en Git
git config --global user.name "Tu Nombre"
git config --global user.email "tu@email.com"

# Inicializar repositorio
git init

# Añadir todos los archivos
git add .

# Primer commit
git commit -m "Initial commit: Sistema de gestión de funcionarios con Java 21"

# Conectar con GitHub (reemplaza TU_USUARIO)
git remote add origin https://github.com/TU_USUARIO/uniauhrh-app.git

# Subir a GitHub
git branch -M main
git push -u origin main
```

### Cada vez que hagas cambios
```bash
# Ver qué archivos cambiaron
git status

# Añadir cambios
git add .

# Hacer commit con mensaje descriptivo
git commit -m "Descripción de los cambios"

# Subir a GitHub
git push
```

---

## Para un Usuario Nuevo (Clonar el Proyecto)

### Windows (PowerShell)

```powershell
# 1. Clonar el repositorio
git clone https://github.com/TU_USUARIO/uniauhrh-app.git
cd uniauhrh-app

# 2. Compilar (asegúrate de tener Java 21 instalado)
.\mvnw.cmd clean package

# 3. Ejecutar
java -jar target\uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

### macOS / Linux

```bash
# 1. Clonar el repositorio
git clone https://github.com/TU_USUARIO/uniauhrh-app.git
cd uniauhrh-app

# 2. Dar permisos al wrapper
chmod +x mvnw

# 3. Compilar
./mvnw clean package

# 4. Ejecutar
java -jar target/uniauhrh-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## Comandos Útiles de Maven

```bash
# Compilar sin empaquetar
.\mvnw.cmd compile          # Windows
./mvnw compile              # macOS/Linux

# Limpiar archivos compilados
.\mvnw.cmd clean            # Windows
./mvnw clean                # macOS/Linux

# Compilar y crear JAR
.\mvnw.cmd package          # Windows
./mvnw package              # macOS/Linux

# Limpiar y recompilar todo
.\mvnw.cmd clean package    # Windows
./mvnw clean package        # macOS/Linux
```

---

## Comandos de Git Útiles

```bash
# Ver el estado actual
git status

# Ver el historial de commits
git log --oneline

# Ver cambios no guardados
git diff

# Descargar cambios de GitHub
git pull

# Ver repositorios remotos
git remote -v

# Crear nueva rama
git checkout -b nombre-rama

# Cambiar de rama
git checkout nombre-rama

# Ver todas las ramas
git branch -a
```

---

## Verificar Instalaciones

```bash
# Verificar Java
java -version
# Debe mostrar: openjdk version "21.x.x"

# Verificar Git
git --version

# Verificar que Maven Wrapper funciona
.\mvnw.cmd --version    # Windows
./mvnw --version        # macOS/Linux
```

---

## Solución Rápida de Problemas

### Si Maven Wrapper no ejecuta (Linux/macOS)
```bash
chmod +x mvnw
./mvnw clean package
```

### Si hay error de Java
```powershell
# Windows - Configurar JAVA_HOME temporalmente
$env:JAVA_HOME="C:\Program Files\Eclipse Adoptium\jdk-21.x.x"
.\mvnw.cmd clean package
```

```bash
# macOS/Linux - Configurar JAVA_HOME temporalmente
export JAVA_HOME=/ruta/a/java21
./mvnw clean package
```

### Si Git no está configurado
```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu@email.com"
```

---

## Flujo de Trabajo Recomendado

1. **Clonar** el repositorio (solo una vez)
2. **Compilar** el proyecto
3. **Ejecutar** para probar
4. **Hacer cambios** en el código
5. **Compilar** nuevamente para verificar
6. **Commit** de los cambios
7. **Push** a GitHub

---

## Enlaces Rápidos

- Descargar Java 21: https://adoptium.net/temurin/releases/?version=21
- Crear repositorio GitHub: https://github.com/new
- Documentación Git: https://git-scm.com/doc
- Tutorial Maven: https://maven.apache.org/guides/getting-started/

---

**Tip:** Guarda este archivo como referencia rápida cuando necesites recordar algún comando.
