<div align="center">

# INSTITUTO POLITÉCNICO NACIONAL
## "Escuela Superior de Cómputo"

<br>

### DESARROLLO DE APLICACIONES 
### MÓVILES NATIVAS 
<br>

## TAREA 1: Elementos de Interfaz con Activities y Fragments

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
**8 de marzo de 2026**

</div>

## Contenidos
- [1. Descripción de la App (Objetivo)](#1-descripción-de-la-app-objetivo)
- [2. Instrucciones de Uso y Navegación](#2-instrucciones-de-uso-y-navegación)
- [3. Estructura y Contenido de los Fragments](#3-estructura-y-contenido-de-los-fragments)
- [4. Requisitos Técnicos Cumplidos](#4-requisitos-técnicos-cumplidos)
- [5. Evidencias (Screenshots)](#5-evidencias-screenshots)

---

# 1. Descripción de la App (Objetivo)

Esta es una aplicación Android desarrollada para demostrar el uso práctico de **Activities** y **Fragments**. Su objetivo principal es explicar y ejemplificar de manera interactiva diferentes elementos de la interfaz de usuario (UI), integrándolos en una temática fluida de exploración (basada en el videojuego Outlast).

---

# 2. Instrucciones de Uso y Navegación

La aplicación cuenta con un sistema de navegación intuitivo que permite al usuario explorar todos los elementos solicitados:

1. **Navegación entre Fragments (Menú Principal):** * Al abrir la app, encontrarás un **menú de navegación inferior (Bottom Navigation View)**.
   * Toca cualquiera de los 5 iconos del menú para alternar instantáneamente entre los diferentes Fragments de la pantalla actual.
2. **Interactividad:**
   * Dentro de cada Fragment, lee la breve explicación (texto gris) y prueba los elementos visuales (escribe en los campos de texto, presiona los botones para ver los mensajes emergentes "Toast", o selecciona las casillas).
3. **Navegación entre Activities:**
   * Para viajar a las siguientes etapas (diferentes Activities), dirígete a los Fragments correspondientes y presiona los botones de acción principales (ej. "INICIAR PROTOCOLO" o "DESCENDER AL LABORATORIO").

---

# 3. Estructura y Contenido de los Fragments

La aplicación supera el requerimiento base implementando 3 Activities, donde la **Activity Principal** (y las subsecuentes) contienen los **5 Fragments requeridos** para explicar los elementos de UI. 

Cada fragment incluye un **título descriptivo**, una **explicación breve (2-3 líneas)** de para qué sirve el elemento, y una **demostración interactiva**:

* **Fragment 1: TextFields:** Contiene campos `EditText` (multilínea y tipo contraseña/numérico) para la entrada de datos por parte del usuario.
* **Fragment 2: Botones:** Demuestra el uso de botones para realizar acciones, incluyendo un `Button` normal, un `ImageButton` con ícono y un `FloatingActionButton`.
* **Fragment 3: Elementos de Selección:** Permite al usuario elegir opciones mediante la implementación de `CheckBox` (selección múltiple), `RadioButton` (selección única mediante `RadioGroup`) y `Switch`.
* **Fragment 4: Listas:** Organiza colecciones de datos utilizando un `ListView` interactivo que responde a los toques del usuario.
* **Fragment 5: Elementos de Información:** Proporciona feedback visual estático y dinámico sin requerir input directo, utilizando `TextView`, `ImageView` y `ProgressBar` (horizontal).

---

# 4. Requisitos Técnicos Cumplidos

✔️ Diferentes Activities implementadas con navegación fluida entre fragments.
✔️ 5 Fragments distintos desarrollados (uno por cada elemento de UI solicitado).
✔️ Todos los fragments son completamente funcionales e interactivos (Intents, Toasts, Listeners).
✔️ Interfaz con diseño limpio, organizado (uso correcto de Layouts y márgenes) y texto 100% en español.
✔️ Funcionalidad de "puente" que conecta de manera lógica los diferentes fragments y Activities.

---

# 5. Evidencias (Screenshots)

A continuación se muestran las capturas de pantalla con el código fuente y el emulador ejecutando cada fragmento funcional.

*(Nota: Se presentan los 5 Fragments base de la Activity Principal correspondientes a la rúbrica, más los Fragments extra desarrollados en las siguientes Activities).*

### Activity 1: Elementos Base (Requisito Principal)
| Elemento UI Evaluado | Vista del Fragmento |
|----------------------|---------------------|
| **1. TextFields** (EditText) | <details><summary>Ver captura</summary><img src="images/frag1.jpeg" width="600"></details> |
| **2. Botones** (Button, ImageButton, FAB) | <details><summary>Ver captura</summary><img src="images/frag2.jpeg" width="600"></details> |
| **3. Selección** (Switch, CheckBox, Radio) | <details><summary>Ver captura</summary><img src="images/frag3.jpeg" width="600"></details> |
| **4. Listas** (ListView) | <details><summary>Ver captura</summary><img src="images/frag4.jpeg" width="600"></details> |
| **5. Información** (TextView, Image, Progress) | <details><summary>Ver captura</summary><img src="images/frag5.jpeg" width="600"></details> |

### Activity 2 y 3: Conexión y Navegación Extra
| Módulo de Exploración | Vista del Fragmento |
|-----------------------|---------------------|
| Elementos Interactivos - Pabellón | <details><summary>Ver captura</summary><img src="images/frag6.jpeg" width="600"></details> |
| Conexión de Activities - Elevador | <details><summary>Ver captura</summary><img src="images/frag7.jpeg" width="600"></details> |
| Interfaz Final - Laboratorio | <details><summary>Ver captura</summary><img src="images/frag8.jpeg" width="600"></details> |