# Diseño y Ejecución de Pipeline CI/CD

Tu tarea es diseñar e implementar un pipeline de CI/CD para un proyecto de backend en una fintech. El pipeline debe incluir etapas de compilación, ejecución de pruebas unitarias, análisis de seguridad y despliegue. El objetivo es asegurar que cada cambio en el código se valide automáticamente antes de ser desplegado en producción.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Implementación de pipelines CI/CD |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 4-5 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición de Requerimientos

**Objetivo:** Identificar y documentar los requerimientos para el pipeline de CI/CD.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Enumera los pasos necesarios para compilar el proyecto.
- Describe las pruebas unitarias que deben ejecutarse y cómo se integrarán en el pipeline.
- Identifica las herramientas y configuraciones necesarias para el análisis de seguridad.
- Especifica las condiciones y pasos para el despliegue del proyecto.

**Entregable:** Documento con los requerimientos del pipeline de CI/CD.

<details>
<summary>Pistas de conocimiento</summary>

- Considera las mejores prácticas para la automatización de pruebas y despliegues.
- Piensa en cómo manejarías las dependencias del proyecto durante la compilación.

</details>

### Fase 2: Configuración del Pipeline

**Objetivo:** Configurar el pipeline de CI/CD con las etapas identificadas en la fase anterior.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Configura la etapa de compilación del proyecto.
- Integra las pruebas unitarias en el pipeline y asegura que se ejecuten automáticamente.
- Configura el análisis de seguridad y verifica que se integre correctamente.
- Define las condiciones y pasos para el despliegue del proyecto.

**Entregable:** Pipeline de CI/CD configurado y funcionando.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que el pipeline debe ser idempotente y reproducible.
- Considera cómo manejarías los fallos en las pruebas o el análisis de seguridad.

</details>

### Fase 3: Optimización y Mejora Continua

**Objetivo:** Optimizar el pipeline de CI/CD y establecer un proceso de mejora continua.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica áreas de optimización en el pipeline (por ejemplo, tiempo de ejecución, recursos utilizados).
- Establece métricas para monitorear el rendimiento del pipeline.
- Propón mejoras para el proceso de CI/CD basándote en las métricas y retroalimentación.
- Documenta las mejoras realizadas y el proceso de mejora continua.

**Entregable:** Pipeline de CI/CD optimizado y documentación del proceso de mejora continua.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de caché para acelerar la compilación.
- Piensa en cómo podrías automatizar la recolección y análisis de métricas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un pipeline de CI/CD y por qué es importante en un proyecto de backend?
- **paraQueSirve**: ¿Para qué sirve cada etapa del pipeline de CI/CD en el contexto del proyecto?
- **comoSeUsa**: ¿Cómo se usa el pipeline de CI/CD para asegurar la calidad del código y la eficiencia del despliegue?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir durante la configuración y ejecución del pipeline de CI/CD?
- **queDecisionesImplica**: ¿Qué decisiones críticas debes tomar al diseñar y optimizar el pipeline de CI/CD?

## Criterios de Evaluacion

- Definición clara de los requerimientos del pipeline de CI/CD.
- Configuración correcta y funcional del pipeline de CI/CD.
- Identificación y manejo de errores comunes en el pipeline.
- Propuesta de mejoras y establecimiento de un proceso de mejora continua.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
