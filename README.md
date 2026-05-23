# 🎨 UPM Arts — Fundamentos de Ingeniería del Software 2026

> **Grupo:** IWSIM22-10 · E.T.S. de Ingeniería en Sistemas Informáticos · Universidad Politécnica de Madrid

---

## 📘 Descripción

Proyecto desarrollado como parte de la asignatura *Fundamentos de Ingeniería del Software* (Grado en Ingeniería en Sistemas Informáticos, ETSISI-UPM) por el grupo **IWSIM22-10**.

**UPM Arts** es una aplicación web diseñada para el nuevo **Centro de Creación Cultural del Campus Sur** de la UPM. Bajo el lema *"Ars longa, vita brevis"*, el sistema permite gestionar la actividad cultural de la comunidad universitaria y ciudadanos externos en las disciplinas de **música**, **pintura** y **teatro**.

Las áreas funcionales del sistema son:

- 👤 **Gestión de Usuarios:** registro y autenticación de participantes (UPM y externos), instructores y administradores, con integración con el servicio externo *UPM Authenticator*.
- 🏛️ **Gestión de Espacios y Recursos:** administración de aulas, talleres y auditorios, junto con su equipamiento.
- 🎭 **Gestión de Actividades:** creación y gestión de sesiones de trabajo libre y cursos con inscripción de participantes.
- 🤝 **Gestión de Asociaciones Culturales:** registro de asociaciones, gestión de miembros y reserva de espacios.

La plataforma es una **aplicación web compatible con HTML5**, con interfaz responsive y cumplimiento estricto de la **LOPD-GDD**.

---

## 📁 Entregables

### Entrega 1 — Requisitos y Análisis

Para esta entrega se generaron los siguientes recursos, disponibles en `Entrega 1/`:

#### 🖼️ Prototipo (`Entrega 1/Prototipo/`)
- `upm-arts-prototipo.html` — Prototipo interactivo que simula el flujo de **registro de usuarios**.
- `UPM-ARTS_prototipo.pdf` — Versión PDF de casos de prueba del prototipo.

#### 📐 Modelado UML (`Entrega 1/Modelado/`)
- **`StarUML/UPM_Arts_Analisis.uml`** — Proyecto StarUML con todos los diagramas del sistema.
- **`Diagramas/Casos_de_Uso/`** — Diagramas de casos de uso por subconjunto de funcionalidades.
- **`Diagramas/Descripciones_Casos_de_Uso/`** — Descripción extendida de un caso de uso por cada integrante.
- **`Diagramas/Diagrama_Clases/`** — Diagrama de clases de análisis completo del sistema.
- **`PDF Recopilatorio/UPM_Arts_Modelado_Completo.pdf`** — PDF con todos los diagramas recopilados.

#### 📋 Requisitos
Gestionados en **Redmine**, con features y requisitos funcionales/no funcionales registrados siguiendo el estándar **IEEE 830**.

---

### Entrega 2 — Diseño, Implementación y Pruebas

Para esta entrega se han generado los siguientes recursos, disponibles en `Entrega 2/`:

#### 📐 Modelado (`Entrega 2/Modelado/`)
- **`Diagrama de Diseño_Completo.uml`** — Proyecto StarUML con el diagrama de clases de diseño, diagrama de componentes y diagrama de despliegue.
- **`Diagrama_Diseño.jpg`** — Diagrama de clases de diseño del sistema (con tipos de datos, parámetros, interfaces y estructura en tres capas).
- **`Diagrama_Componentes.jpg`** — Diagrama de componentes arquitectónicos del sistema.
- **`Diagrama_Despliegue.jpg`** — Diagrama de despliegue que representa la implantación del sistema.
- **`Diagrama_Diseño.pdf`** — PDF recopilatorio con los tres diagramas anteriores (diseño, componentes y despliegue).

#### 🔧 Construcción (`Entrega 2/Construcción/Implementacion_IWSIM22_10/`)
- Código fuente en **Java** sobre Eclipse con estructura de proyecto **Maven** (`maven-archetype-quickstart`).
- Implementación de las funcionalidades de **alta y acceso de usuarios**, coherente con el diagrama de clases de diseño.
- Integración del componente externo **UPM Authenticator** (`ExternalLDAP`, librería `externals-5.1`).
- Persistencia de usuarios mediante **fichero de texto plano** (atributos separados por `;`).
- Interfaz gráfica mediante **CLI** (Command Line Interface).
- Carpeta `test/` con pruebas unitarias **JUnit** de caja negra y caja blanca de los métodos controladores.

#### 🧪 Pruebas (`Entrega 2/Pruebas/`)
- **`Pruebas_Unitarias.pdf`** — Especificación teórica de casos de prueba de caja negra y caja blanca de los métodos controladores relativos al alta y acceso de usuarios.
- **`Pruebas_Aceptacion.pdf`** — Especificación, ejecución y documentación de las pruebas de validación de las funcionalidades de alta y acceso de usuarios, con capturas de pantalla.
- **`Trazabilidad.pdf`** — Documento de trazabilidad desde la definición del requisito hasta las pruebas de aceptación, pasando por todos los artefactos relacionados del proyecto.

---

## 🛠️ Herramientas Utilizadas

| Herramienta | Uso |
|---|---|
| [Redmine](https://fis.etsisi.upm.es/projects/upmfis-iwsim22-10) | Gestión de requisitos y seguimiento del proyecto |
| [GitLab](https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10) | Control de versiones y entrega de artefactos |
| StarUML | Modelado UML (análisis y diseño) |
| Eclipse + Maven | Implementación Java del sistema |
| JUnit | Pruebas unitarias de caja negra y caja blanca |
| HTML | Prototipo interactivo de la interfaz (Entrega 1) |
| Moodle UPM | Entrega oficial de la documentación |

---

## 📁 Estructura del Repositorio

```
Repositorio-IWSIM22-10/
├── Entrega 1/
│   ├── Prototipo/
│   │   ├── upm-arts-prototipo.html
│   │   └── UPM-ARTS_prototipo.pdf
│   └── Modelado/
│       ├── StarUML/
│       │   └── UPM_Arts_Analisis.uml
│       ├── Diagramas/
│       │   ├── Casos_de_Uso/
│       │   │   ├── CU_Gestion_Usuarios.jpg
│       │   │   ├── CU_Gestion_Espacios.png
│       │   │   ├── CU_Gestion_Actividades.png
│       │   │   └── CU_Asociaciones_Culturales.png
│       │   ├── Descripciones_Casos_de_Uso/
│       │   │   ├── CU01_Descripcion_SofiaMerino.pdf
│       │   │   ├── CU02_Descripcion_YifeiZheng.pdf
│       │   │   ├── CU03_Descripcion_AliciaLafuente.pdf
│       │   │   ├── CU04_Descripcion_JilingLi.pdf
│       │   │   └── CU05_Descripcion_DavidFidalgo.pdf
│       │   └── Diagrama_Clases/
│       │       └── Diagrama_Clases_Analisis.png
│       └── PDF Recopilatorio/
│           └── UPM_Arts_Modelado_Completo.pdf
│
├── Entrega 2/
│   ├── Modelado/
│   │   ├── Diagrama de Diseño_Completo.uml
│   │   ├── Diagrama_Componentes.jpg
│   │   ├── Diagrama_Despliegue.jpg
│   │   ├── Diagrama_Diseño.jpg
│   │   └── Diagrama_Diseño.pdf
│   ├── Construcción/
│   │   └── Implementacion_IWSIM22_10/
│   │       └── (proyecto Maven con src/main y src/test)
│   └── Pruebas/
│       ├── Pruebas_Unitarias.pdf
│       ├── Pruebas_Aceptacion.pdf
│       └── Trazabilidad.pdf
│
└── README.md
```

---

## ⚙️ Instrucciones de Acceso

### Acceso a Redmine
1. Accede al proyecto: [https://fis.etsisi.upm.es/projects/upmfis-iwsim22-10](https://fis.etsisi.upm.es/projects/upmfis-iwsim22-10)
2. Consulta la wiki para ver la especificación de requisitos completa (IEEE 830).
3. Los requisitos funcionales y no funcionales están registrados como *issues*.

### Acceso al Repositorio GitLab
1. Clona el repositorio:
   ```bash
   git clone https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10.git
   ```
2. Los diagramas de la Entrega 1 se encuentran en `Entrega 1/Modelado/Diagramas/`.
3. Los diagramas de la Entrega 2 se encuentran en `Entrega 2/Modelado/`.
4. El proyecto StarUML de análisis puede abrirse con [StarUML](https://staruml.io/) desde `Entrega 1/Modelado/StarUML/UPM_Arts_Analisis.uml`.
5. El proyecto StarUML de diseño puede abrirse desde `Entrega 2/Modelado/Diagrama de Diseño_Completo.uml`.
6. El código fuente puede importarse en Eclipse como proyecto Maven desde `Entrega 2/Construcción/Implementacion_IWSIM22_10/`.
7. El prototipo HTML puede abrirse directamente en cualquier navegador desde `Entrega 1/Prototipo/upm-arts-prototipo.html`.

---

## 👥 Equipo de Desarrollo

| Nombre | Nº Matrícula | Líder de fase |
|---|---|---|
| Sofia Merino Fernández | @bv0143 | Especificación de Requisitos |
| Yifei Zheng | @bv0077 | Análisis |
| Alicia Lafuente Sanz | @bv0195 | Diseño |
| Jiling Li | @bv0393 | Implementación |
| David Fidalgo Jiménez | @bu0090 | Pruebas |

---

## 🔗 Enlaces de Interés

- 📌 Redmine del proyecto: [https://fis.etsisi.upm.es/projects/upmfis-iwsim22-10](https://fis.etsisi.upm.es/projects/upmfis-iwsim22-10)
- 📌 GitLab del proyecto: [https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10](https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10)

---

🗓️ **Versión:** v2.0.0 — Segunda entrega (E2, 2025-2026). Diseño UML (clases de diseño, componentes y despliegue), implementación Java con Maven y pruebas unitarias/aceptación con JUnit.

*© 2026 ETSISI-UPM — Proyecto académico de Fundamentos de Ingeniería del Software.*