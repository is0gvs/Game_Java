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

---

## 🎮 Estado Actual del Proyecto (¿Qué hace el juego hasta ahora?)

Actualmente, el proyecto se encuentra en la **Fase 1: Motor Céntrico y Principios POO**. 
En lugar de gráficos, tenemos un motor de consola 100% funcional que simula la interacción dentro de un colegio demostrando las reglas de herencia y diseño estructural.

Hasta el momento, el juego es capaz de:
1. **Gestionar la moral colectiva de la escuela (GameManager):** Utiliza un patrón arquitectónico ("Observer") donde el colegio comienza con 100 puntos de moral. Las acciones de cualquier estudiante notifican y modifican de inmediato esta salud global.
2. **Reconocer Entidades Diferentes (Polimorfismo):** Todas las personas son `NPC` (Personajes No Jugables) y estos tienen el método `interact()`, pero actúan radicalmente distinto gracias a la re-escritura (Override) de sus clases:
   - **El Bully (Bravucón):** Resta moral masivamente (10 puntos).
   - **La Víctima:** Causa empatía y, al interactuar positivamente, incrementa la moral (+15).
3. **Manejar Eventos Terminales:** Si la moral global de la escuela baja de 30 puntos por no atender a las víctimas y dejar a los bravucones sueltos, el sistema entra en modo de alerta roja ("Tower Defense Mode").

## 🛠️ ¿Cómo hacer cambios o añadir nuevas cosas?

¡Todos los cambios que propongan sus integrantes son bienvenidos! Dado que usamos un diseño de programación fuertemente orientado a objetos, el código está muy limpio y es muy modular.

Si quieren **agregar un nuevo personaje** (por ejemplo: un Profesor que te da consejos, o el Director de la escuela):
1. Ve a la carpeta `src/rpg/`.
2. Crea un nuevo archivo `.java` (por ejemplo, `Teacher.java`).
3. Haz que herede de `NPC`. Te pedirá obligatoriamente que programes el método `interact()`.
4. En ese `interact()`, pon qué ocurre cuando hablas con el profesor (quizás suma +5 de moral llamando a `gm.addMorale(5)`).
5. Abre el archivo principal de ejecución (`src/SimulationDemo.java`), instancia tu profesor (`Teacher maestro = new Teacher()`) y agrega una opción más en el Menú Principal (ej: `Scanner` Opción 5).

Si quieren cambiar la **cantidad de daño o recompensa**:
1. Solo deben abrir los archivos `src/rpg/Bully.java` o `src/rpg/Victim.java`.
2. Modifiquen las variables de encapsulamiento básico `aggressionLevel` o `gratitudeLevel` en la parte superior de sus respectivas clases.

**Recuerda los pasos de Git para aportar tus cambios:**
1. Edita el archivo `.java` que desees.
2. En tu terminal o consola usa: `git add .`
3. Guarda el comentario sobre tu cambio: `git commit -m "Añadí el nuevo NPC Profesor"`
4. Empuja el código hacia la nube de Github para que los demás lo vean: `git push origin main`
