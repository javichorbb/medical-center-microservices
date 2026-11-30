# Centro Médico – Sistema Integrado de Microservicios

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud_Eureka-2026.0.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![H2 Database](https://img.shields.io/badge/H2_Database-0000BB?style=for-the-badge&logo=databricks&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger_UI-OpenAPI_3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

## Descripción

Sistema web completo para la gestión integral de un **Centro Médico**, implementado bajo una arquitectura orientada a microservicios en **3 niveles** (fachada, compuestos de proceso y atómicos con descubrimiento en Eureka). Permite al personal administrativo programar horarios y franjas de atención de médicos, a las enfermeras registrar pacientes en su primera cita y aperturar su historia clínica, a los pacientes solicitar citas por especialidad y a los médicos registrar atenciones médicas con recetas y análisis clínicos.

---

## Comandos Rápidos (Un Solo Comando)

Ejecuta estos scripts desde PowerShell en la raíz del proyecto (`Clase 10`):

| Acción | Comando | Qué hace |
|---|---|---|
| **Compilar todo** | `.\compilar-todo.ps1` | Compila los 19 proyectos Maven (`.jar` sin tests). |
| **Ejecutar todo** | `.\iniciar-todo.ps1` | Levanta los 19 servicios en 5 tandas con límite `-Xms64m -Xmx192m` (logs en `.\logs\`). |
| **Detener todo** | `.\detener-todo.ps1` | Detiene todos los procesos Java del proyecto registrados en `.pids.txt` o residuales. |
| **Limpiar (`clean`)** | `.\limpiar-todo.ps1` | Elimina las carpetas `target\` y `.jar` pesados de los 19 proyectos **sin borrar `data\`**. |

> **Recompilar y reiniciar en una línea:**
> ```powershell
> .\detener-todo.ps1; .\compilar-todo.ps1; .\iniciar-todo.ps1
> ```

---

## Accesos Principales

- **Frontend Web (Bootstrap 5):** [http://localhost:8099/](http://localhost:8099/)
- **Eureka Server Dashboard:** [http://localhost:8761](http://localhost:8761)
- **Swagger UI (`MicroCompBase`):** [http://localhost:8099/swagger-ui/index.html](http://localhost:8099/swagger-ui/index.html)

---

## Detalle de Microservicios y Endpoints Principales

### Infraestructura

#### **CentroMedicoEurekaServer** (`8761`)
Servidor de descubrimiento donde se registran los 18 microservicios de negocio para resolverse por nombre lógico (`http://Micro...`).
- `GET http://localhost:8761` — Panel web de Eureka con el estado (`UP`) de todas las instancias.

---

### Nivel 1 y 2: Microservicios Compuestos (`compuestos/`)

#### 1. **MicroCompBase** (`8099`) — `/base-compuesto`
Fachada principal del sistema que sirve la interfaz web en `http://localhost:8099/` y centraliza las llamadas hacia los 4 compuestos de proceso y catálogos de apoyo.
- `POST /base-compuesto/programacion/grabar` — Registra programación de horario (delegado a `8090`).
- `POST /base-compuesto/programacion/agregarFranja` — Agrega franja horaria de hasta 20 min.
- `DELETE /base-compuesto/programacion/quitarFranja/{idFranja}` — Elimina una franja horaria.
- `GET /base-compuesto/programacion/buscar/{id}` · `GET /base-compuesto/programacion/listar` — Consulta programaciones.
- `POST /base-compuesto/cita/grabar` · `GET /base-compuesto/cita/buscar/{id}` · `GET /base-compuesto/cita/listar` — Gestión de citas (delegado a `8091`).
- `POST /base-compuesto/atencion/cesta-receta/agregar` · `GET /base-compuesto/atencion/cesta-receta` · `DELETE /base-compuesto/atencion/cesta-receta/quitar/{idMedicamento}` — Cesta de receta médica.
- `POST /base-compuesto/atencion/cesta-analisis/agregar` · `GET /base-compuesto/atencion/cesta-analisis` · `DELETE /base-compuesto/atencion/cesta-analisis/quitar/{idAnalisis}` — Cesta de análisis clínicos.
- `POST /base-compuesto/atencion/grabar` · `GET /base-compuesto/atencion/buscar/{id}` · `GET /base-compuesto/atencion/listar` — Registro y consulta de atenciones (delegado a `8092`).
- `POST /base-compuesto/historia/grabar` · `GET /base-compuesto/historia/buscar/{id}` · `GET /base-compuesto/historia/paciente/{idPaciente}` · `GET /base-compuesto/historia/listar` — Apertura y consulta de historias clínicas (delegado a `8093`).
- `POST /base-compuesto/personal/validar` · `POST /base-compuesto/enfermera/validar` — Autenticación de personal y enfermera para la UI.
- `GET /base-compuesto/medicos` · `GET /base-compuesto/medicamentos` · `GET /base-compuesto/analisis` · `GET /base-compuesto/paciente/dni/{dni}` — Catálogos y búsqueda de apoyo UI.

#### 2. **MicroCompProgramacionHorario** (`8090`) — `/programacion-compuesto`
Orquesta el **Proceso 1 (Programación de Horarios)**: valida personal y médico, registra la cabecera de programación y administra franjas horarias de máximo 20 minutos.
- `POST /programacion-compuesto/grabar` — Crea una programación (`idPersonal`, `idMedico`, `fecha`, `consultorio`).
- `POST /programacion-compuesto/agregarFranja` — Valida intervalo `<= 20` min y registra la franja en la programación.
- `DELETE /programacion-compuesto/quitarFranja/{idFranja}` — Quita una franja y devuelve la programación actualizada.
- `GET /programacion-compuesto/buscar/{id}` — Devuelve la programación consolidada con `personal`, `medico` y `franjasHorarias`.
- `GET /programacion-compuesto/especialidad/{especialidad}` — Lista programaciones y franjas filtradas por especialidad médica.
- `GET /programacion-compuesto/listar` — Lista todas las programaciones consolidadas.

#### 3. **MicroCompCita** (`8091`) — `/cita-compuesto`
Orquesta el **Proceso 2 (Solicitud de Cita Médica)**: consulta especialidades/médicos, valida paciente y franja `DISPONIBLE`, graba la cita y marca la franja como `RESERVADA`.
- `POST /cita-compuesto/grabar` — Reserva cita (`idFranja`, `idPaciente`) validando disponibilidad.
- `GET /cita-compuesto/buscar/{id}` — Devuelve la cita enriquecida con `paciente`, `medico`, `programacion` y `franja`.
- `GET /cita-compuesto/listar` — Lista todas las citas consolidadas.
- `GET /cita-compuesto/medicos/especialidades` — Lista las especialidades médicas disponibles.
- `GET /cita-compuesto/medicos/especialidad/{especialidad}` — Lista los médicos de una especialidad.

#### 4. **MicroCompAtencion** (`8092`) — `/atencion-compuesto`
Orquesta el **Proceso 3 (Atención Médica)**: administra las cestas temporales de medicamentos y análisis, valida cita e historia clínica del paciente, graba la atención médica completa, limpia las cestas y marca la cita como `ATENDIDA`.
- `POST /atencion-compuesto/cesta-receta/agregar` · `GET /atencion-compuesto/cesta-receta` · `DELETE /atencion-compuesto/cesta-receta/quitar/{idMedicamento}` — Gestión de cesta de medicamentos.
- `POST /atencion-compuesto/cesta-analisis/agregar` · `GET /atencion-compuesto/cesta-analisis` · `DELETE /atencion-compuesto/cesta-analisis/quitar/{idAnalisis}` — Gestión de cesta de análisis clínicos.
- `POST /atencion-compuesto/grabar` — Graba la atención (`idCita`, `idMedico`, `diagnostico`, `tratamiento`) junto con las cestas actuales.
- `GET /atencion-compuesto/buscar/{id}` — Devuelve la atención consolidada con `medico`, `recetaMedica` y `analisisClinicos`.
- `GET /atencion-compuesto/historia/{idHistoria}` — Lista las atenciones asociadas a una historia clínica.
- `GET /atencion-compuesto/listar` — Lista todas las atenciones registradas.

#### 5. **MicroCompHistoria** (`8093`) — `/historia-compuesto`
Orquesta el **Proceso 4 (Historia Clínica)**: valida a la enfermera, registra al paciente en su primera cita (o lo busca por DNI/ID), apertura su historia clínica y consolida su historial de atenciones médicas.
- `POST /historia-compuesto/grabar` — Registra paciente (si es nuevo) y apertura historia clínica (`idEnfermera` + datos del paciente o `idPaciente`).
- `GET /historia-compuesto/buscar/{id}` — Devuelve la historia completa con `enfermera`, `paciente` y `atencionesMedicas`.
- `GET /historia-compuesto/paciente/{idPaciente}` — Busca la historia clínica completa por ID de paciente.
- `GET /historia-compuesto/listar` — Lista todas las historias clínicas consolidadas.

---

### Nivel 3: Microservicios Atómicos (`atomicos/`)

#### 1. **MicroPersonal** (`8010`) — `/personal`
Gestiona los datos y autenticación del personal administrativo.
- `POST /personal/validar` — Valida credenciales (`dni`, `password`).
- `POST /personal/grabar` — Registra personal.
- `GET /personal/{id}` · `GET /personal/dni/{dni}` · `GET /personal/listar` — Consultas de personal.
- `PUT /personal/{id}` · `DELETE /personal/{id}` — Actualización y eliminación.

#### 2. **MicroMedico** (`8011`) — `/medicos`
Catálogo de médicos y especialidades médicas.
- `POST /medicos/grabar` — Registra un médico.
- `GET /medicos/{id}` · `GET /medicos/dni/{dni}` · `GET /medicos/listar` — Consultas de médicos.
- `GET /medicos/especialidades` · `GET /medicos/especialidad/{especialidad}` — Filtro por especialidad.
- `PUT /medicos/{id}` · `DELETE /medicos/{id}` — Actualización y eliminación.

#### 3. **MicroProgramacionHorario** (`8012`) — `/programaciones`
Persiste la cabecera de programación de horarios (`idPersonal`, `idMedico`, `fecha`, `consultorio`, `estado`).
- `POST /programaciones/grabar` — Crea una programación.
- `GET /programaciones/{id}` · `GET /programaciones/medico/{idMedico}` · `GET /programaciones/listar` — Consultas.
- `PUT /programaciones/{id}` · `DELETE /programaciones/{id}` — Actualización y eliminación.

#### 4. **MicroFranjaHoraria** (`8013`) — `/franjas`
Persiste los intervalos horarios (`horaInicio`, `horaFin`, `estado`) asociados a cada programación.
- `POST /franjas/grabar` — Registra una franja horaria.
- `GET /franjas/{id}` · `GET /franjas/programacion/{idProgramacion}` · `GET /franjas/disponibles/{idProgramacion}` · `GET /franjas/listar` — Consultas de franjas.
- `PUT /franjas/{id}/estado/{estado}` · `PUT /franjas/{id}` · `DELETE /franjas/{id}` — Cambio de estado (`DISPONIBLE` / `RESERVADA`), edición y eliminación.

#### 5. **MicroPaciente** (`8014`) — `/pacientes`
Gestiona los datos personales de los pacientes.
- `POST /pacientes/grabar` — Registra un paciente.
- `GET /pacientes/{id}` · `GET /pacientes/dni/{dni}` · `GET /pacientes/listar` — Consultas por ID, DNI o listado completo.
- `PUT /pacientes/{id}` · `DELETE /pacientes/{id}` — Actualización y eliminación.

#### 6. **MicroCita** (`8015`) — `/citas`
Persiste las citas médicas (`idFranja`, `idPaciente`, `estado`).
- `POST /citas/grabar` — Registra una cita médica.
- `GET /citas/{id}` · `GET /citas/paciente/{idPaciente}` · `GET /citas/listar` — Consultas de citas.
- `PUT /citas/{id}/estado/{estado}` · `DELETE /citas/{id}` — Cambio de estado (`RESERVADA` / `ATENDIDA`) y eliminación.

#### 7. **MicroMedicamento** (`8016`) — `/medicamentos`
Catálogo de medicamentos disponibles para recetas médicas.
- `POST /medicamentos/grabar` — Registra un medicamento.
- `GET /medicamentos/{id}` · `GET /medicamentos/listar` — Consulta individual y catálogo completo.

#### 8. **MicroAnalisis** (`8017`) — `/analisis`
Catálogo de tipos de análisis clínicos disponibles.
- `POST /analisis/grabar` — Registra un tipo de análisis.
- `GET /analisis/{id}` · `GET /analisis/listar` — Consulta individual y catálogo completo.

#### 9. **MicroCestaReceta** (`8018`) — `/cesta-receta`
Cesta temporal en memoria para acumular los medicamentos de una receta antes de grabar la atención.
- `POST /cesta-receta/agregar` — Agrega medicamento (`idMedicamento`, `nombre`, `dosis`, `cantidad`).
- `GET /cesta-receta/listar` — Lista los ítems actuales de la cesta.
- `DELETE /cesta-receta/quitar/{idMedicamento}` · `DELETE /cesta-receta/limpiar` — Quita un ítem o vacía la cesta.

#### 10. **MicroCestaAnalisis** (`8019`) — `/cesta-analisis`
Cesta temporal en memoria para acumular los análisis clínicos solicitados antes de grabar la atención.
- `POST /cesta-analisis/agregar` — Agrega análisis (`idAnalisis`, `descripcion`, `tipo`, `indicacion`).
- `GET /cesta-analisis/listar` — Lista los ítems actuales de la cesta.
- `DELETE /cesta-analisis/quitar/{idAnalisis}` · `DELETE /cesta-analisis/limpiar` — Quita un ítem o vacía la cesta.

#### 11. **MicroAtencion** (`8020`) — `/atencion`
Persiste la atención médica (`AtencionMedica`) junto con sus tablas detalle (`DetalleReceta` y `DetalleAnalisis`).
- `POST /atencion/grabar` — Graba la atención con sus detalles de receta y análisis.
- `GET /atencion/buscar/{idAtencion}` — Busca una atención por su ID.
- `GET /atencion/historia/{idHistoria}` — Lista todas las atenciones de una historia clínica.
- `GET /atencion/listar` — Lista todas las atenciones.

#### 12. **MicroEnfermera** (`8021`) — `/enfermeras`
Gestiona el catálogo y autenticación de enfermeras.
- `POST /enfermeras/validar` — Valida credenciales (`dni`, `password`).
- `POST /enfermeras/grabar` — Registra una enfermera.
- `GET /enfermeras/{id}` · `GET /enfermeras/dni/{dni}` · `GET /enfermeras/listar` — Consultas de enfermeras.

#### 13. **MicroHistoria** (`8022`) — `/historia`
Persiste la apertura de historias clínicas (`idEnfermera`, `idPaciente`, `fechaApertura`).
- `POST /historia/grabar` — Apertura una historia clínica.
- `GET /historia/buscar/{idHistoria}` · `GET /historia/paciente/{idPaciente}` · `GET /historia/listar` — Consultas por ID, por paciente o listado general.

---

## Flujo Recomendado en el Frontend (`http://localhost:8099/`)

1. **1. Horarios:** Inicia sesión como Personal (ej. DNI `12345678`, clave `123456`), crea la programación para un médico y agrega sus franjas horarias.
2. **4. Historia Clínica:** Inicia sesión como Enfermera (ej. DNI `44556677`, clave `123456`), registra al paciente (1ra cita) y apertura su historia clínica.
3. **2. Citas:** Valida al paciente por DNI, consulta horarios disponibles por especialidad y reserva una franja.
4. **3. Atención:** Selecciona la cita `RESERVADA` (toma automáticamente el médico de la cita), agrega medicamentos/análisis a las cestas si aplica, registra diagnóstico y tratamiento, y graba la atención en la historia clínica.
5. **Botones JSON (`JSON ID` / `JSON Listar`):** Disponibles en cada pestaña para abrir el JSON directamente en una nueva pestaña.

---

## Estructura del Repositorio

- `CentroMedicoEurekaServer/` — Servidor de descubrimiento (`8761`).
- `atomicos/` — Los 13 microservicios atómicos con sus bases H2 en `data/`.
- `compuestos/` — Los 4 compuestos de proceso (`8090`–`8093`) y `MicroCompBase` (`8099`).
- `logs/` — Logs de ejecución generados por `iniciar-todo.ps1`.
- `compilar-todo.ps1`, `iniciar-todo.ps1`, `detener-todo.ps1`, `limpiar-todo.ps1` — Automatización completa en PowerShell.
