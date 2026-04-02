# Simulador AntiBullying (Versión Java)

Este repositorio contiene la adaptación a interfaz de consola del juego contra el Acoso Escolar (Anti-Bullying Game), desarrollado utilizando los conceptos de **Programación Orientada a Objetos** en Java. Se incluye la aplicación de abstracción, herencia, encapsulamiento, polimorfismo y diseño con interfaces (Patrón Observer).

## Requisitos Previos

Asegúrate de que tus compañeros tengan instalado en su máquina local:
1. **Java Development Kit (JDK):** Versión 8 o superior.
2. **Git:** Para clonar el repositorio.

Para verificar si Java está correctamente instalado, pueden abrir una consola y ejecutar:
```bash
java -version
javac -version
```

## Instrucciones para el Grupo

### 1. Clonar el repositorio
Una vez reciban el enlace, deben abrir una terminal (o consola de comandos / PowerShell) y ejecutar:

```bash
git clone https://github.com/is0gvs/Game_Java.git
```

### 2. Navegar a la carpeta del código fuente
Después de clonarlo, hay que ingresar al directorio del proyecto y posteriormente a la carpeta de código fuente `src`:

```bash
cd Game_Java
cd src
```

### 3. Compilar el simulador
Estando ubicados en la carpeta `src`, ejecuta el compilador de Java (`javac`) asegurándote de incluir todos los paquetes. Este comando compilará todas las carpetas y el archivo principal:

**En Windows (PowerShell/CMD):**
```bash
javac core/*.java interfaces/*.java rpg/*.java SimulationDemo.java
```

**En Linux / Mac OSX:**
```bash
javac core/*.java interfaces/*.java rpg/*.java SimulationDemo.java
```

### 4. Iniciar la Simulación 
Una vez realizada la compilación sin errores (se habrán generado los archivos `.class`), podrás arrancar el simulador ejecutando la clase principal `SimulationDemo`:

```bash
java SimulationDemo
```

---

## Uso del Simulador y Comandos

Inmediatamente verás por terminal un Menú Interactivo como este:
```text
--- INICIANDO SIMULACIÓN DE POO (JAVA) ---
Iniciando entidad base: Protagonista Estudiante
Jugador configurado y listo para explorar la escuela.

Bienvenido al colegio. Eres Protagonista Estudiante

==== MENÚ PRINCIPAL ====
Moral global del colegio (GameManager): 100
1. Moverse por los pasillos
2. Interactuar con El Bravucón
3. Interactuar con Estudiante Victima
4. Salir del juego
Elige una opción: 
```

**¿Cómo funciona?**
* Opción **1**: Simularás moverte por la escuela.
* Opción **2**: Demuestra el Polimorfismo. Al interactuar con el *Bully*, la Moral pública bajará (y notará a todos mediante el Patrón *Observer* de `GameManager`).
* Opción **3**: Demuestra el Polimorfismo por otra vía de herencia. Al interactuar con la *Victim*, subirás puntos a cambio.

Toda tu entrada es supervisada por la clase `Scanner` estándar y el ciclo dura hasta que eliges la opción `4` para concluir la simulación.
