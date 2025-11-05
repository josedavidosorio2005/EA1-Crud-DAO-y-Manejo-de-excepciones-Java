# 📤 Guía Paso a Paso: Subir Proyecto a GitHub

## Prerrequisitos

✅ Tener Git instalado ([Descargar aquí](https://git-scm.com/downloads))  
✅ Tener una cuenta en GitHub ([Crear cuenta](https://github.com/signup))

---

## Paso 1: Configurar Git (Solo la Primera Vez)

Abre PowerShell en la carpeta del proyecto y ejecuta:

```powershell
# Configura tu nombre (aparecerá en los commits)
git config --global user.name "Tu Nombre Completo"

# Configura tu email (debe ser el mismo de GitHub)
git config --global user.email "tu_email@ejemplo.com"

# Verificar configuración
git config --list
```

---

## Paso 2: Inicializar Repositorio Git Local

```powershell
# Inicializa Git en la carpeta actual
git init

# Verifica que se creó la carpeta .git
ls -Force  # PowerShell
dir /a     # CMD
```

---

## Paso 3: Añadir Archivos al Repositorio

```powershell
# Añade TODOS los archivos del proyecto
git add .

# Verifica qué archivos se añadieron
git status
```

**Deberías ver en verde:**
- `src/`
- `sql/`
- `pom.xml`
- `README.md`
- `COMANDOS.md`
- `.gitignore`
- `mvnw`, `mvnw.cmd`

**NO deberías ver:**
- `target/` (excluido por .gitignore)
- `data/` (excluido por .gitignore)

---

## Paso 4: Hacer el Primer Commit

```powershell
# Crea el primer commit con un mensaje descriptivo
git commit -m "Initial commit: Sistema de gestión de funcionarios con Java 21"

# Verifica el commit
git log --oneline
```

---

## Paso 5: Crear Repositorio en GitHub

1. **Abre tu navegador** y ve a: https://github.com/new

2. **Completa el formulario:**
   - **Repository name:** `uniauhrh-app` (o el nombre que prefieras)
   - **Description:** "Sistema de gestión de funcionarios - IUDIGITAL Antioquia con Java 21"
   - **Visibilidad:** 
     - ✅ **Public** - Cualquiera puede ver el código
     - ⬜ **Private** - Solo tú y colaboradores pueden verlo
   - **NO marques:**
     - ❌ Add a README file (ya tienes uno)
     - ❌ Add .gitignore (ya tienes uno)
     - ❌ Choose a license

3. **Click en "Create repository"**

---

## Paso 6: Conectar Repositorio Local con GitHub

Después de crear el repositorio, GitHub te mostrará instrucciones. Sigue estos pasos:

```powershell
# Conecta tu repositorio local con GitHub
# Reemplaza TU_USUARIO con tu nombre de usuario de GitHub
git remote add origin https://github.com/TU_USUARIO/uniauhrh-app.git

# Verifica la conexión
git remote -v
```

**Ejemplo:**
Si tu usuario es `juanperez`, el comando sería:
```powershell
git remote add origin https://github.com/juanperez/uniauhrh-app.git
```

---

## Paso 7: Subir el Código a GitHub

```powershell
# Renombra la rama principal a 'main' (estándar de GitHub)
git branch -M main

# Sube el código a GitHub
git push -u origin main
```

**Si es tu primera vez**, Git te pedirá autenticación:

### Opción A: Usar GitHub CLI (Recomendado)
1. Instalar GitHub CLI: https://cli.github.com/
2. Ejecutar: `gh auth login`
3. Seguir las instrucciones

### Opción B: Usar Token de Acceso Personal
1. Ve a: https://github.com/settings/tokens
2. Click en "Generate new token (classic)"
3. Selecciona permisos: `repo` (todos)
4. Copia el token generado
5. Cuando Git pida contraseña, pega el token

---

## Paso 8: Verificar que Todo se Subió

1. **Abre tu navegador** y ve a:
   ```
   https://github.com/TU_USUARIO/uniauhrh-app
   ```

2. **Verifica que aparezcan:**
   - ✅ Todos los archivos del proyecto
   - ✅ README.md bien formateado
   - ✅ Carpeta `src/` con el código
   - ✅ Carpeta `sql/` con los scripts
   - ✅ `pom.xml`
   - ✅ Maven Wrapper (`mvnw`, `mvnw.cmd`)

3. **NO deberían aparecer:**
   - ❌ Carpeta `target/`
   - ❌ Carpeta `data/`
   - ❌ Archivos `.class`

---

## 🎉 ¡Listo! Tu Proyecto Está en GitHub

### Comparte tu proyecto:

**URL de tu repositorio:**
```
https://github.com/TU_USUARIO/uniauhrh-app
```

**Clonar el proyecto (para otros usuarios):**
```bash
git clone https://github.com/TU_USUARIO/uniauhrh-app.git
```

---

## 🔄 Actualizaciones Futuras

Cada vez que hagas cambios en el proyecto:

```powershell
# 1. Ver qué cambió
git status

# 2. Añadir cambios
git add .

# 3. Hacer commit con mensaje descriptivo
git commit -m "Descripción de los cambios realizados"

# 4. Subir a GitHub
git push
```

**Ejemplos de mensajes de commit:**
- `"Agrega validación de email en formulario"`
- `"Corrige error al eliminar funcionarios"`
- `"Actualiza README con nuevas instrucciones"`
- `"Mejora diseño de la interfaz principal"`

---

## ⚠️ Solución de Problemas Comunes

### Error: "remote origin already exists"
```powershell
# Elimina el remote actual y vuelve a añadirlo
git remote remove origin
git remote add origin https://github.com/TU_USUARIO/uniauhrh-app.git
```

### Error: "failed to push some refs"
```powershell
# Descarga cambios del repositorio remoto primero
git pull origin main --allow-unrelated-histories
git push -u origin main
```

### Error: "Permission denied"
- Verifica que iniciaste sesión en GitHub
- Usa un token de acceso personal en lugar de contraseña
- O instala GitHub CLI: `gh auth login`

### Olvidé configurar user.name o user.email
```powershell
# Configúralos ahora
git config --global user.name "Tu Nombre"
git config --global user.email "tu@email.com"

# Si ya hiciste un commit, modifica el último
git commit --amend --reset-author
```

---

## 📝 Checklist Final

Antes de considerar que tu proyecto está listo:

- [ ] Repositorio creado en GitHub
- [ ] Código subido correctamente
- [ ] README.md se ve bien en GitHub
- [ ] .gitignore funciona (target/ y data/ no están en GitHub)
- [ ] Puedes ver todo el código en la interfaz de GitHub
- [ ] Has probado clonar el proyecto en otra carpeta
- [ ] El proyecto compila después de clonarlo
- [ ] Has compartido la URL con tus compañeros/profesor

---

## 🎓 Recursos Adicionales

- [Tutorial Git en Español](https://www.atlassian.com/es/git/tutorials)
- [Guía GitHub](https://docs.github.com/es)
- [Git Cheat Sheet](https://education.github.com/git-cheat-sheet-education.pdf)
- [Video: Git y GitHub para Principiantes](https://www.youtube.com/results?search_query=git+github+tutorial+español)

---

**¡Felicitaciones! Tu proyecto ahora está disponible en GitHub para que otros lo vean y usen. 🚀**
