# Centro Médico – Sistema Integrado de Microservicios

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud_Eureka-2026.0.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![H2 Database](https://img.shields.io/badge/H2_Database-0000BB?style=for-the-badge&logo=databricks&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger_UI-OpenAPI_3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

## Descripción

Sistema web completo para la gestión integral de un **Centro Médico**, implementado bajo una arquitectura orientada a microservicios en **2 niveles** (compuestos de proceso y atómicos con descubrimiento en Eureka). Permite al personal administrativo programar horarios seleccionando franjas de un catálogo mediante cesta, a las enfermeras registrar pacientes en su primera cita y aperturar su historia clínica, a los pacientes solicitar citas por especialidad y a los médicos registrar atenciones médicas con recetas y análisis clínicos.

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

- **Frontend Web (Bootstrap 5):** Abrir `frontend/index.html` en el navegador (consume directamente `8090`–`8093`).
- **Eureka Server Dashboard:** [http://localhost:8761](http://localhost:8761)
- **Swagger UI Compuestos:**
  - Horarios: [http://localhost:8090/swagger-ui/index.html](http://localhost:8090/swagger-ui/index.html)
  - Citas: [http://localhost:8091/swagger-ui/index.html](http://localhost:8091/swagger-ui/index.html)
  - Atención: [http://localhost:8092/swagger-ui/index.html](http://localhost:8092/swagger-ui/index.html)
  - Historia: [http://localhost:8093/swagger-ui/index.html](http://localhost:8093/swagger-ui/index.html)

---

## Detalle de Microservicios y Endpoints Principales

### Infraestructura

#### **CentroMedicoEurekaServer** (`8761`)
Servidor de descubrimiento donde se registran los 18 microservicios de negocio para resolverse por nombre lógico (`http://Micro...`).
- `GET http://localhost:8761` — Panel web de Eureka con el estado (`UP`) de todas las instancias.

---

### Nivel 1: Microservicios Compuestos (`compuestos/`)

#### 1. **MicroCompProgramacionHorario** (`8090`) — `/programacion-compuesto`
Orquesta el **Proceso 1 (Programación de Horarios)**: valida personal y médico, gestiona la cesta de franjas horarias (`MicroCestaFranja`) desde el catálogo (`MicroFranjaHoraria`) y graba la programación con su detalle (`DetalleProgramacion`).
- `POST /programacion-compuesto/cesta-franja/agregar` · `GET /programacion-compuesto/cesta-franja` · `DELETE /programacion-compuesto/cesta-franja/quitar/{idFranja}` — Cesta de franjas horarias.
- `POST /programacion-compuesto/grabar` — Crea una programación (`idPersonal`, `idMedico`, `fecha`, `consultorio`) con las franjas de la cesta.
- `GET /programacion-compuesto/buscar/{id}` — Devuelve la programación consolidada con `personal`, `medico` y `franjasHorarias`.
- `GET /programacion-compuesto/especialidad/{especialidad}` — Lista programaciones y franjas filtradas por especialidad médica.
- `GET /programacion-compuesto/listar` — Lista todas las programaciones consolidadas.
- `POST /programacion-compuesto/personal/validar` · `GET /programacion-compuesto/medicos` · `GET /programacion-compuesto/franjas` — Apoyo UI.

#### 2. **MicroCompCita** (`8091`) — `/cita-compuesto`
Orquesta el **Proceso 2 (Solicitud de Cita Médica)**: consulta especialidades/médicos, valida la historia clínica del paciente y turno `(idProgramacion, idFranja)` `DISPONIBLE`, graba la cita y marca el turno como `RESERVADO`.
- `POST /cita-compuesto/grabar` — Reserva cita (`idProgramacion`, `idFranja`, `idHistoria`) validando disponibilidad.
- `GET /cita-compuesto/buscar/{id}` — Devuelve la cita enriquecida con `paciente`, `medico`, `programacion` y `franja`.
- `GET /cita-compuesto/listar` — Lista todas las citas consolidadas.
- `GET /cita-compuesto/medicos/especialidades` · `GET /cita-compuesto/medicos/especialidad/{especialidad}` · `GET /cita-compuesto/paciente/dni/{dni}` — Consultas y apoyo UI.

#### 3. **MicroCompAtencion** (`8092`) — `/atencion-compuesto`
Orquesta el **Proceso 3 (Atención Médica)**: administra las cestas temporales de medicamentos y análisis, valida cita e historia clínica del paciente, graba la atención médica completa, limpia las cestas y marca la cita como `ATENDIDA`.
- `POST /atencion-compuesto/cesta-receta/agregar` · `GET /atencion-compuesto/cesta-receta` · `DELETE /atencion-compuesto/cesta-receta/quitar/{idMedicamento}` — Gestión de cesta de medicamentos.
- `POST /atencion-compuesto/cesta-analisis/agregar` · `GET /atencion-compuesto/cesta-analisis` · `DELETE /atencion-compuesto/cesta-analisis/quitar/{idAnalisis}` — Gestión de cesta de análisis clínicos.
- `POST /atencion-compuesto/grabar` — Graba la atención (`idCita`, `idMedico`, `diagnostico`, `tratamiento`) junto con las cestas actuales.
- `GET /atencion-compuesto/buscar/{id}` — Devuelve la atención consolidada con `medico`, `recetaMedica` y `analisisClinicos`.
- `GET /atencion-compuesto/historia/{idHistoria}` · `GET /atencion-compuesto/listar` — Consultas de atenciones.
- `GET /atencion-compuesto/medicamentos` · `GET /atencion-compuesto/analisis` — Catálogos de apoyo UI.

#### 4. **MicroCompHistoria** (`8093`) — `/historia-compuesto`
Orquesta el **Proceso 4 (Historia Clínica)**: valida a la enfermera, registra al paciente en su primera cita (o lo busca por DNI/ID), apertura su historia clínica y consolida su historial de atenciones médicas.
- `POST /historia-compuesto/grabar` — Registra paciente (si es nuevo) y apertura historia clínica (`idEnfermera` + datos del paciente o `idPaciente`).
- `GET /historia-compuesto/buscar/{id}` · `GET /historia-compuesto/paciente/{idPaciente}` · `GET /historia-compuesto/paciente/dni/{dni}` · `GET /historia-compuesto/listar` — Consultas de historias clínicas.
- `POST /historia-compuesto/enfermera/validar` — Autenticación de enfermera para la UI.

---

### Nivel 2: Microservicios Atómicos (`atomicos/`)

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
Persiste la cabecera de programación de horarios (`idPersonal`, `idMedico`, `fecha`, `consultorio`, `estado`) y su detalle muchos-a-muchos `DetalleProgramacion` (`idProgramacion`, `idFranja`, `estado`).
- `POST /programaciones/grabar` — Crea una programación junto con sus detalles de franjas.
- `GET /programaciones/{id}` · `GET /programaciones/medico/{idMedico}` · `GET /programaciones/listar` — Consultas de cabecera.
- `GET /programaciones/{id}/detalles` · `GET /programaciones/{id}/detalle/{idFranja}` — Consulta franjas asignadas y su estado.
- `PUT /programaciones/{id}/franja/{idFranja}/estado/{estado}` — Actualiza el estado (`DISPONIBLE` / `RESERVADO`) de una franja en esa programación.
- `PUT /programaciones/{id}` · `DELETE /programaciones/{id}` — Actualización y eliminación.

#### 4. **MicroFranjaHoraria** (`8013`) — `/franjas`
Catálogo fijo de bloques horarios de 20 minutos (`08:00` a `22:00`, `horaInicio`, `horaFin`).
- `GET /franjas/listar` · `GET /franjas/{id}` — Consulta del catálogo de franjas.
- `POST /franjas/grabar` · `DELETE /franjas/{id}` — Registro y eliminación en catálogo.

#### 5. **MicroPaciente** (`8014`) — `/pacientes`
Gestiona los datos personales de los pacientes.
- `POST /pacientes/grabar` — Registra un paciente.
- `GET /pacientes/{id}` · `GET /pacientes/dni/{dni}` · `GET /pacientes/listar` — Consultas por ID, DNI o listado completo.
- `PUT /pacientes/{id}` · `DELETE /pacientes/{id}` — Actualización y eliminación.

#### 6. **MicroCita** (`8015`) — `/citas`
Persiste las citas médicas (`idProgramacion`, `idFranja`, `idHistoria`, `estado`).
- `POST /citas/grabar` — Registra una cita médica.
- `GET /citas/{id}` · `GET /citas/historia/{idHistoria}` · `GET /citas/listar` — Consultas de citas.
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

#### 14. **MicroCestaFranja** (`8023`) — `/cesta-franja`
Cesta temporal en memoria para acumular las franjas del catálogo antes de grabar una programación horaria.
- `POST /cesta-franja/agregar` — Agrega una franja (`idFranja`, `horaInicio`, `horaFin`).
- `GET /cesta-franja/listar` — Lista las franjas actuales de la cesta.
- `DELETE /cesta-franja/quitar/{idFranja}` · `DELETE /cesta-franja/limpiar` — Quita una franja o vacía la cesta.

---

## Flujo Recomendado en el Frontend (`frontend/index.html`)

1. **1. Horarios:** Inicia sesión como Personal (ej. DNI `12345678`, clave `123456`), agrega franjas del catálogo a la cesta (`MicroCestaFranja`), elige médico/fecha/consultorio y graba la programación.
2. **4. Historia Clínica:** Inicia sesión como Enfermera (ej. DNI `44556677`, clave `123456`), registra al paciente (1ra cita) y apertura su historia clínica.
3. **2. Citas:** Valida al paciente por DNI, consulta horarios disponibles por especialidad y reserva una franja.
4. **3. Atención:** Selecciona la cita `RESERVADA` (toma automáticamente el médico de la cita), agrega medicamentos/análisis a las cestas si aplica, registra diagnóstico y tratamiento, y graba la atención en la historia clínica.
5. **Botones JSON (`JSON ID` / `JSON Listar`):** Disponibles en cada pestaña para abrir el JSON directamente en una nueva pestaña.

---

## Estructura del Repositorio

- `CentroMedicoEurekaServer/` — Servidor de descubrimiento (`8761`).
- `atomicos/` — Los 14 microservicios atómicos con sus bases H2 en `data/`.
- `compuestos/` — Los 4 microservicios compuestos de proceso (`8090`–`8093`).
- `frontend/` — Interfaz web en Bootstrap 5 (`index.html`).
- `logs/` — Logs de ejecución generados por `iniciar-todo.ps1`.
- `compilar-todo.ps1`, `iniciar-todo.ps1`, `detener-todo.ps1`, `limpiar-todo.ps1` — Automatización completa en PowerShell.
