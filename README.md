# 🎨 UPM Arts — Fundamentos de Ingeniería del Software 2026

> **Grupo:** IWSIM22-10 · E.T.S. de Ingeniería en Sistemas Informáticos · Universidad Politécnica de Madrid

---

## 📘 Descripción

Proyecto desarrollado como **Entrega 1 (Requisitos y Análisis)** de la asignatura *Fundamentos de Ingeniería del Software* (Grado en Ingeniería en Sistemas Informáticos, ETSISI-UPM) por el grupo **IWSIM22-10**.

**UPM Arts** es una aplicación web diseñada para el nuevo **Centro de Creación Cultural del Campus Sur** de la UPM. Bajo el lema *"Ars longa, vita brevis"*, el sistema permite gestionar la actividad cultural de la comunidad universitaria y ciudadanos externos en las disciplinas de **música**, **pintura** y **teatro**.

Las áreas funcionales del sistema son:

- 👤 **Gestión de Usuarios:** registro y autenticación de participantes (UPM y externos), instructores y administradores, con integración con el servicio externo *UPM Authenticator*.
- 🏛️ **Gestión de Espacios y Recursos:** administración de aulas, talleres y auditorios, junto con su equipamiento.
- 🎭 **Gestión de Actividades:** creación y gestión de sesiones de trabajo libre y cursos con inscripción de participantes.
- 🤝 **Gestión de Asociaciones Culturales:** registro de asociaciones, gestión de miembros y reserva de espacios.

La plataforma es una **aplicación web compatible con HTML5**, con interfaz responsive y cumplimiento estricto de la **LOPD-GDD**.

---

## 📁 Entregables

Para esta entrega se han generado los siguientes recursos, disponibles en el repositorio:

### 🖼️ Prototipo
Localizado en `Entrega 1/Prototipo/`

- `upm-arts-prototipo.html` — Prototipo interactivo de la interfaz que simula el flujo de **registro de usuarios**.
- `UPM-ARTS_prototipo.pdf` — Versión PDF de casos de prueba del prototipo.

### 📐 Modelado UML
Localizado en `Entrega 1/Modelado/`

- **`StarUML/UPM_Arts_Analisis.uml`** — Proyecto StarUML con todos los diagramas del sistema.
- **`Diagramas/Casos_de_Uso/`** — Diagramas de casos de uso por subconjunto de funcionalidades.
- **`Diagramas/Descripciones_Casos_de_Uso/`** — Descripción extendida de un caso de uso por cada integrante del equipo.
- **`Diagramas/Diagrama_Clases/`** — Diagrama de clases de análisis completo del sistema.
- **`PDF Recopilatorio/UPM_Arts_Modelado_Completo.pdf`** — Documento PDF con todos los diagramas recopilados.

### 📋 Requisitos
Gestionados en la plataforma **Redmine** del proyecto, con features, requisitos funcionales y no funcionales registrados siguiendo el estándar **IEEE**.

---

## 🛠️ Herramientas Utilizadas

| Herramienta | Uso |
|---|---|
| [Redmine](https://fis.etsisi.upm.es/projects/upmfis-iwsim22-10) | Gestión de requisitos y seguimiento del proyecto |
| [GitLab](https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10) | Control de versiones y entrega de artefactos |
| StarUML | Modelado UML (casos de uso y diagrama de clases) |
| HTML | Prototipo interactivo de la interfaz (`upm-arts-prototipo.html`, `UPM-ARTS_prototipo.pdf`) |
| Moodle UPM | Entrega oficial de la documentación |

---

## 📁 Estructura del Repositorio

```
Repositorio-IWSIM22-10/
├── Entrega 1/
│   ├── Prototipo/
│   │   ├── upm-arts-prototipo.html
│   │   └── UPM-ARTS_prototipo.pdf
│   │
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
2. Los diagramas UML se encuentran en `Entrega 1/Modelado/Diagramas/`.
3. El proyecto StarUML puede abrirse con [StarUML](https://staruml.io/) desde `Entrega 1/Modelado/StarUML/UPM_Arts_Analisis.uml`.
4. El prototipo HTML puede abrirse directamente en cualquier navegador desde `Entrega 1/Prototipo/upm-arts-prototipo.html`.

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
- 📌 GitLab del proyecto: [https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10](https://gitlab.etsisi.upm.es/bv0143/upmfis-iwsim22-10

---

🗓️ **Versión:** v1.0.0 — Primera entrega (E1, 2025-2026). Especificación de Requisitos (IEEE 830), prototipo HTML y modelado UML completo.

*© 2026 ETSISI-UPM — Proyecto académico de Fundamentos de Ingeniería del Software.*