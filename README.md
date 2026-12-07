# Dodo Client 0.6.1 — Minecraft 1.21.11 / Fabric / Java 21

Código fuente. Compilar en el repositorio JJFOOX-CLIENT- con Actions (Gradle build). El artefacto debe ser Dodo-Client-0.6.1.jar. No instalar simultáneamente el JAR anterior: conserva el mismo mod ID jjfooxclient y las mismas configuraciones jjfoox-client.properties.

- SHIFT derecho: menú de módulos, HUD y nueva pestaña CAMARA.
- C: zoom con transición suave, porcentaje configurable, sin cambiar la opción FOV de Minecraft.
- ALT: Freelook en tercera persona mientras se mantiene pulsada la tecla. Activar primero en CAMARA (desactivado por defecto para respetar reglas de servidores).
- F5: nametag propio, opción de desactivar en CAMARA.
- Discord: integración IPC local experimental para Windows, sin enviar nombre o dirección del servidor. Crear aplicación Dodo Client en https://discord.com/developers/applications, copiar Application ID. Abrir config/jjfoox-client.properties con Minecraft cerrado y establecer discord.applicationId=ID y discord.enabled=true. Discord de escritorio debe estar abierto. No usar token ni secret. Si no hay archivo, abrir menú y guardar primero. El nombre de la aplicación en Discord depende del portal.

Los mixins están escritos contra los mappings oficiales de 1.21.11. No se ejecutó Gradle ni Minecraft en este entorno. Probar compilación, zoom, ALT, F5 y RPC antes de distribuir. El launcher y su icono requieren una actualización separada cuando exista el JAR nuevo.
