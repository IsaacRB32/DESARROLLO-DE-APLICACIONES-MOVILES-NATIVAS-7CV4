<div align="center">

# INSTITUTO POLITÉCNICO NACIONAL
## "Escuela Superior de Cómputo"

<br>

### DESARROLLO DE APLICACIONES 
### MÓVILES NATIVAS 
<br>

## TAREA 3:  Backend de la Práctica 2

<br>
<br>

**ALUMNO:**                   
**ROJAS BARRÓN ISAAC - 2023630463**   

<br>

**PROFESOR:**
**GABRIEL HURTADO AVILÉS**

<br>

**GRUPO:**
**7CV4**

<br>

**FECHA DE ENTREGA:**
**13 de marzo de 2026**

</div>


---

## 1. Introducción
Este proyecto demuestra el ciclo completo de comunicación entre una aplicación móvil nativa y un servicio backend profesional. Se desarrolló un servidor utilizando **Node.js y Express**, el cual fue contenerizado mediante **Docker Compose** para garantizar la portabilidad del entorno. 

La aplicación Android, desarrollada en **Kotlin** con arquitectura de **Views (XML)** y **Material Design 3**, consume los servicios REST a través de la librería **Retrofit**. Se implementó persistencia de datos con **SQLite** y seguridad en contraseñas mediante **Bcrypt**.

## 2. Estructura del Proyecto
El repositorio está organizado de la siguiente manera:
* `/backend`: Contiene el código de Node.js, `Dockerfile` y `docker-compose.yml`.
* `/app`: Proyecto de Android Studio con la lógica de conexión y diseño UI.

## 3. Instrucciones de Ejecución

### Levantamiento del Backend
1. Navegar a la carpeta del backend: `cd backend`
2. Ejecutar el contenedor: `docker-compose up --build`
3. El servidor estará disponible en `http://localhost:5000` (o la IP local de la PC).

### Ejecución de la App Android
1. Abrir la carpeta `app` en Android Studio.
2. Asegurarse de que el dispositivo móvil (o emulador) esté en la misma red que la PC.
3. Actualizar la `BASE_URL` en `NetworkModule.kt` con la IP de la máquina host.
4. Compilar y ejecutar en el dispositivo.

---

## 4. Desarrollo (Evidencias)

### Ejercicio 1: Conexión y verificación de la API
Verificación exitosa del endpoint raíz (`GET /`) que confirma la comunicación activa entre el dispositivo y el servidor.

<details>
  <summary>📸 <b>Clic para ver captura del TextView diciendo "API activa</b></summary>
  <p align="center">
    <a href="./screenshots/uno.png">
      <img src="./screenshots/uno.png" width="350" alt="Captura de pantalla" />
    </a>
    <br>
    <em>(Clic en la imagen para ampliar)</em>
  </p>
</details>


### Ejercicio 2: Pantalla de Registro
Envío de datos mediante `POST /registro` con persistencia en base de datos y validación de usuarios duplicados.

* **Caso Exitoso:**
            <details>
            <summary>📸 <b>Clic para ver Caso Exitoso</b></summary>
            <p align="center">
                <a href="./screenshots/dos.png">
                <img src="./screenshots/dos.png" width="350" alt="Captura de pantalla" />
                </a>
                <br>
                <em>(Clic en la imagen para ampliar)</em>
            </p>
            </details>

* **Caso Usuario Duplicado:**
            <details>
            <summary>📸 <b>Clic para ver Caso Usuario Duplicado</b></summary>
            <p align="center">
                <a href="./screenshots/tres.png">
                <img src="./screenshots/tres.png" width="350" alt="Captura de pantalla" />
                </a>
                <br>
                <em>(Clic en la imagen para ampliar)</em>
            </p>
            </details>
---

### Ejercicio 3: Pantalla de Login y Navegación
Autenticación de credenciales y flujo de navegación hacia la pantalla de bienvenida personalizada.

* **Login Fallido:**
    <details>
  <summary>📸 <b>Clic para ver Login Fallido</b></summary>
  <p align="center">
    <a href="./screenshots/cuatro.png">
      <img src="./screenshots/cuatro.png" width="350" alt="Captura de pantalla" />
    </a>
    <br>
    <em>(Clic en la imagen para ampliar)</em>
  </p>
</details>

* **Login Exitoso y Pantalla de Bienvenida:**
    <details>
  <summary>📸 <b>Clic para ver captura del Ejercicio</b></summary>
  <p align="center">
    <a href="./screenshots/cinco.png">
      <img src="./screenshots/cinco.png" width="350" alt="Captura de pantalla" />
    </a>
    <br>
    <em>(Clic en la imagen para ampliar)</em>
  </p>
</details>

---

### Ejercicio 4: Manejo de errores de red
Prueba de resiliencia desconectando el servidor Docker. La aplicación captura la excepción y notifica al usuario sin cerrarse.

> **[Pega aquí la captura de la app mostrando el error de red]**

<details>
  <summary>📸 <b>Clic para ver captura del Ejercicio</b></summary>
  <p align="center">
    <a href="./screenshots/seis.png">
      <img src="./screenshots/seis.png" width="350" alt="Captura de pantalla" />
    </a>
    <br>
    <em>(Clic en la imagen para ampliar)</em>
  </p>
</details>
---

## 5. Conclusiones
El desarrollo de esta práctica permitió comprender los retos de la comunicación en redes locales, especialmente el manejo de **Firewalls** y perfiles de red en Windows. Se logró implementar un flujo asíncrono eficiente mediante **Corrutinas de Kotlin**, asegurando que la experiencia de usuario sea fluida incluso ante fallos de conexión.

## 6. Bibliografía
* Google Developers. (2026). *Retrofit: A type-safe HTTP client for Android and Java*. 
* Docker Inc. (2026). *Docker Compose Documentation*.
* Express.js. (2026). *Fast, unopinionated, minimalist web framework for Node.js*.