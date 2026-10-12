# Ejercicio 2.1.10 - Contenedor de Estado Global y Auditoría de Seguridad
## Contexto del Problema
- En una aplicación de alta seguridad, todas las acciones críticas realizadas por operadores (como transferencias o modificaciones de privilegios) deben pasar por un auditor central de seguridad que registre la traza inmutable de auditoría con identificadores de sesión y marcas temporales.
## Objetivo
- Diseñar un Singleton robusto de grado empresarial que combine seguridad contra alteraciones, consistencia de estado y trazabilidad estricta.
### Requisitos funcionales:
* Registrar eventos de auditoría asegurando que guarden un orden cronológico estricto e inalterable.
* Permitir la validación de la cantidad total de registros almacenados y la consulta de la traza completa de eventos.
### Restricciones técnicas:
* La implementación del Singleton debe ser resistente a intentos de duplicación mediante mecanismos avanzados de protección de instancias.
* La gestión interna del estado de auditoría debe ser totalmente segura ante entornos de ejecución multihilo avanzados.
# Salida por Consola
<img width="1164" height="402" alt="image" src="https://github.com/user-attachments/assets/af9eed5d-2d42-40fe-b8a0-dc23c5005f02" />
