🏎️ Proyecto Carrera

Aplicación de consola desarrollada en Java como proyecto académico del ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM).

El proyecto simula un campeonato de carreras en el que varios participantes compiten en diferentes pruebas, registrando su progreso y acumulando puntos para determinar la clasificación general.

El objetivo principal del proyecto es aplicar conceptos de Programación Orientada a Objetos (POO) y desarrollar una aplicación estructurada utilizando diferentes clases con responsabilidades independientes.

✨ Características
👥 Creación dinámica de participantes.
🏁 Configuración del número de carreras del campeonato.
🎲 Simulación de carreras mediante valores aleatorios.
📊 Seguimiento del progreso de cada participante.
🏆 Clasificación de los participantes según el resultado de cada carrera.
⭐ Sistema de puntuación por posición.
📈 Clasificación general del campeonato.
💻 Interfaz de interacción mediante consola.
🛠️ Tecnologías y conceptos

Tecnología principal

☕ Java

Conceptos aplicados

Programación Orientada a Objetos (POO)
Clases y objetos
Encapsulamiento
Arrays
Métodos y constructores
Estructuras de control
Bucles
Entrada de datos mediante Scanner
Generación de valores aleatorios
Ordenación de elementos
Gestión de estados durante una simulación
🧩 Arquitectura del proyecto

El proyecto está dividido en varias clases, cada una con una responsabilidad concreta:

Proyecto_Carrera/
└── src/
    ├── Main.java
    ├── Car.java
    ├── Race.java
    └── Championship.java
Main.java

Punto de entrada de la aplicación. Se encarga de recoger la configuración inicial y crear los participantes y el campeonato.

Car.java

Representa a cada participante de la competición y mantiene su información, incluyendo equipo, kilómetros recorridos y puntos obtenidos.

Race.java

Gestiona la simulación individual de una carrera, el progreso de los participantes y la clasificación final.

Championship.java

Gestiona el conjunto de carreras, asigna los puntos obtenidos y genera la clasificación general del campeonato.

🚀 Ejecución
Requisitos
Java JDK 8 o superior
Un IDE compatible con Java, como IntelliJ IDEA, Eclipse o Visual Studio Code
Instalación

Clona el repositorio:

git clone https://github.com/AntonioVG9/Proyecto_Carrera.git

Abre el proyecto en tu IDE y ejecuta:

Main.java

La aplicación solicitará inicialmente el número de participantes y el número de carreras que tendrá el campeonato.

📸 Ejemplo de funcionamiento

La aplicación muestra por consola el progreso de cada participante durante la carrera y, posteriormente, la clasificación obtenida.

🏎️ ¡Bienvenido a la Copa Pistón!

¿Cuántos coches van a participar?
4

¿Cuántas carreras tendrá este campeonato?
3

¡Comienza el campeonato!

Carrera número: 1
Esta carrera tendrá una longitud de 37 km.

Coche 1 avanza 3 km
Coche 2 avanza 2 km
Coche 3 avanza 1 km
...

=== CARRERA 1 ===
1º - Coche 2 [10 puntos]
2º - Coche 1 [8 puntos]
3º - Coche 4 [6 puntos]
4º - Coche 3 [0 puntos]
🎯 Objetivo del proyecto

Este proyecto forma parte de mi aprendizaje como estudiante de Desarrollo de Aplicaciones Multiplataforma (DAM) y representa una práctica de los fundamentos de Java y de la Programación Orientada a Objetos.

Actualmente estoy ampliando mis conocimientos en desarrollo de software y creando nuevos proyectos para aplicar estos conceptos en situaciones cada vez más completas.

👨‍💻 Autor

Antonio Manuel Valle García

🎓 Estudiante de Desarrollo de Aplicaciones Multiplataforma (DAM)

📍 Huelva, España

🔗 GitHub

Proyecto desarrollado con fines académicos y de aprendizaje.
