# JJFOOX CLIENT 0.1.0 — prototipo de código fuente
Minecraft Java 1.21.11 / Fabric / Java 21.

Incluye código inicial para HUD FPS, coordenadas, ping y teclas WASD; menú de mods en Shift derecho y persistencia local. Paleta dorado #CC9417, café #38251D, azul marino #14243D. Los botones usan widgets vanilla en esta etapa. No incluye launcher, menú principal de Minecraft reemplazado, animaciones, cosméticos ni optimizaciones externas todavía.

## Compilar
Sube el contenido de esta carpeta (incluida .github) a un repositorio GitHub. En Actions, ejecuta Build JJFOOX CLIENT y descarga el artefacto si la compilación termina correctamente. Alternativamente instala JDK 21 y Gradle 9.2.1 y ejecuta `gradle build` desde esta carpeta. El JAR estará en build/libs.

## Probar
Instala Fabric para Minecraft 1.21.11 y Fabric API compatible. Copia el JAR compilado a la carpeta mods del perfil. Inicia Minecraft, entra a un mundo y presiona Shift derecho. No instalar en el servidor Purpur.

## Estado
Código fuente sin compilación ni prueba de juego en el entorno de creación. Puede requerir ajustes de API o versiones de dependencias. No se distribuyen archivos de Minecraft ni se solicita ninguna contraseña.

## 0.5.0
SHIFT derecho > módulos > botón +: estilo individual con escala, color (paleta), opacidad, borde, fondo, sombra y esquinas. El editor usa las dimensiones escaladas; los bordes dorados solo aparecen al arrastrar. Ajustes controla transparencia del menú. Los perfiles anteriores se conservan. Requiere compilar y probar en Minecraft; launcher y rendimiento se actualizan por separado.
