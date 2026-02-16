# Laboratorio 2 - Reto 7: Control Remoto Mágico

## Escuela Colombiana de Ingeniería Julio Garavito

### Diseño Orientado a Servicios Web (DOSW)

---

## Autores

- **Camilo Alfonso León Acosta**
- **Roger Mauricio Durán Guacaneme**

---

## Descripción del Proyecto

El presente proyecto constituye la implementación del **Reto 7** correspondiente al Laboratorio 2 de la asignatura Diseño Orientado a Servicios Web. El sistema desarrollado simula un control remoto inteligente capaz de gestionar múltiples dispositivos domóticos mediante la aplicación del patrón de diseño **Command**.

El sistema permite controlar diversos dispositivos del hogar (luces, puertas, música y persianas) a través de una interfaz unificada, manteniendo un historial completo de operaciones que facilita la trazabilidad de acciones y la capacidad de deshacer comandos previamente ejecutados.

---

## Patrón de Diseño Implementado

### Command Pattern (Patrón Comando)

El patrón Command es un patrón de diseño de comportamiento que encapsula una solicitud como un objeto, permitiendo parametrizar clientes con diferentes solicitudes, encolar o registrar solicitudes, y soportar operaciones reversibles.

#### Componentes del Patrón

1. **Command (Interfaz)**: Define la interfaz común para todos los comandos concretos
2. **ConcreteCommand**: Implementaciones específicas de comandos para cada acción
3. **Receiver**: Los dispositivos que realizan las acciones (Luz, Puerta, Música, Persiana)
4. **Invoker**: El ControlRemoto que gestiona y ejecuta los comandos
5. **Client**: La aplicación principal que configura y utiliza el sistema

---

## Estructura del Proyecto

```
ElControlRemotoMagico/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── DuranLeon/
│   │               └── Reto7/
│   │                   ├── Command.java                    # Interfaz del patrón Command
│   │                   ├── ControlRemoto.java              # Invoker - Gestor de comandos
│   │                   ├── Reto7ControlRemoto.java         # Clase principal
│   │                   ├── EncenderLuzCommand.java         # Comando: Encender luz
│   │                   ├── AbrirPuertaCommand.java         # Comando: Abrir puerta
│   │                   ├── ReproducirMusicaCommand.java    # Comando: Reproducir música
│   │                   ├── AjustarVolumenCommand.java      # Comando: Ajustar volumen
│   │                   ├── AbrirPersianaCommand.java       # Comando: Abrir persiana
│   │                   ├── Luz.java                        # Receiver: Dispositivo luz
│   │                   ├── Puerta.java                     # Receiver: Dispositivo puerta
│   │                   ├── Musica.java                     # Receiver: Dispositivo música
│   │                   └── Persiana.java                   # Receiver: Dispositivo persiana
│   └── test/
│       └── java/
│           └── com/
│               └── DuranLeon/
│                   └── Reto7/
│                       └── AppTest.java
└── pom.xml
```

---

## Funcionalidades Implementadas

### 1. Gestión de Dispositivos

El sistema permite controlar los siguientes dispositivos domóticos:

- **Luces**: Encendido y apagado de luces en diferentes ubicaciones
- **Puertas**: Apertura y cierre de puertas
- **Sistema de Música**: Reproducción y pausado de música, ajuste de volumen
- **Persianas**: Apertura y cierre de persianas

### 2. Sistema de Comandos

Cada acción sobre un dispositivo está encapsulada en un comando que implementa:

- **Ejecución**: Realiza la acción sobre el dispositivo
- **Deshacer**: Revierte la acción previamente ejecutada
- **Descripción**: Proporciona información textual de la acción
- **Usuario**: Registra quién ejecutó el comando

### 3. Control Remoto (Invoker)

El control remoto centraliza la gestión de comandos ofreciendo:

- **Ejecución de comandos**: Procesa y ejecuta comandos sobre dispositivos
- **Historial de acciones**: Mantiene un registro completo de operaciones realizadas
- **Funcionalidad de deshacer**: Permite revertir comandos específicos por índice
- **Resumen por usuario**: Genera estadísticas de uso por usuario
- **Visualización del historial**: Presenta las acciones ejecutadas con información detallada

### 4. Trazabilidad de Usuarios

El sistema registra el usuario que ejecuta cada comando, permitiendo:

- Auditabilidad de acciones
- Análisis de patrones de uso por usuario
- Generación de reportes estadísticos

---

## Requisitos del Sistema

### Software Necesario

- **Java Development Kit (JDK)**: Versión 7 o superior
- **Apache Maven**: Para la gestión de dependencias y construcción del proyecto
- **IDE recomendado**: IntelliJ IDEA, Eclipse o NetBeans

### Dependencias

El proyecto utiliza las siguientes dependencias especificadas en `pom.xml`:

```xml
<dependencies>
    <dependency>
        <groupId>junit</groupId>
        <artifactId>junit</artifactId>
        <version>4.11</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

## Compilación y Ejecución

### Compilar el Proyecto

```bash
cd ElControlRemotoMagico
mvn clean compile
```

### Empaquetar el Proyecto

```bash
mvn clean package
```

### Ejecutar las Pruebas

```bash
mvn test
```

### Ejecutar la Aplicación

```bash
mvn exec:java -Dexec.mainClass="com.DuranLeon.Reto7.Reto7ControlRemoto"
```

O bien, después de compilar:

```bash
java -cp target/classes com.DuranLeon.Reto7.Reto7ControlRemoto
```

---

## Guía de Uso

### Flujo de Interacción

1. **Inicio del programa**: El sistema solicita el número de acciones a registrar
2. **Registro de acciones**: Para cada acción:
   - Se ingresa el nombre del usuario
   - Se selecciona el dispositivo y la acción a realizar
   - El comando se ejecuta y registra en el historial
3. **Visualización del historial**: Se muestran todas las acciones realizadas
4. **Operación de deshacer**: El usuario puede seleccionar una acción del historial para revertir
5. **Resumen por usuario**: Se presenta un análisis estadístico de las acciones por usuario

### Ejemplo de Interacción

```
control remoto

Número de acciones a registrar: 3

Acción 1-
Usuario: Camilo
Menú de dispositivos y acciones:
1. Encender luz de la sala
2. Abrir puerta principal
3. Reproducir música en la sala
4. Ajustar volumen de música
5. Abrir persiana de ventana principal
Seleccione: 1

Acción 2-
Usuario: Roger
...
```

---

## Conceptos de Ingeniería de Software Aplicados

### Principios SOLID

1. **Single Responsibility Principle**: Cada clase tiene una única responsabilidad bien definida
2. **Open/Closed Principle**: El sistema es extensible para nuevos comandos sin modificar código existente
3. **Liskov Substitution Principle**: Todos los comandos son intercambiables a través de la interfaz Command
4. **Interface Segregation Principle**: La interfaz Command es específica y cohesiva
5. **Dependency Inversion Principle**: El ControlRemoto depende de abstracciones (Command) no de implementaciones concretas

### Ventajas del Patrón Command

- **Desacoplamiento**: Separa el objeto que invoca la operación del que la ejecuta
- **Extensibilidad**: Facilita la adición de nuevos comandos sin modificar código existente
- **Reversibilidad**: Implementación natural de operaciones deshacer/rehacer
- **Historial**: Registro automático de operaciones para auditoría
- **Parametrización**: Los comandos pueden ser parametrizados y encolados

---

## Casos de Uso

### CU-01: Encender Luz
**Actor**: Usuario  
**Descripción**: El usuario enciende una luz específica mediante el control remoto  
**Precondición**: El sistema está operativo  
**Postcondición**: La luz se enciende y la acción queda registrada en el historial

### CU-02: Deshacer Acción
**Actor**: Usuario  
**Descripción**: El usuario revierte una acción previamente ejecutada  
**Precondición**: Existe al menos una acción en el historial  
**Postcondición**: La acción seleccionada se deshace y el sistema refleja el cambio

### CU-03: Consultar Historial
**Actor**: Usuario  
**Descripción**: El usuario visualiza todas las acciones realizadas  
**Precondición**: El sistema está operativo  
**Postcondición**: Se muestra el listado completo de acciones con sus detalles

---

## Diagramas

### Diagrama de Clases Simplificado

```
┌─────────────┐
│   Command   │◄─────────────────┐
│  <<interface>>│                 │
├─────────────┤                  │
│ +ejecutar() │                  │
│ +deshacer() │                  │
└──────▲──────┘                  │
       │                         │
       │ implements              │
       │                         │
   ┌───┴────────────────┐        │
   │                    │        │ manages
┌──┴──────────────┐  ┌──┴─────────────┐    ┌──────────────┐
│EncenderLuzCmd   │  │ AbrirPuertaCmd │    │ControlRemoto │
├─────────────────┤  ├────────────────┤    ├──────────────┤
│ -luz: Luz       │  │ -puerta: Puerta│    │ -historial   │
│ -usuario: String│  │ -usuario: String│   ├──────────────┤
└─────────────────┘  └────────────────┘    │ +ejecutarCmd()│
                                            │ +deshacerCmd()│
                                            │ +mostrarHist()│
                                            └──────────────┘
```

---

## Posibles Extensiones

El diseño modular del sistema permite futuras extensiones tales como:

1. **Nuevos dispositivos**: Televisores, termostatos, cámaras de seguridad
2. **Comandos compuestos**: Macros que ejecuten múltiples acciones
3. **Persistencia**: Almacenamiento del historial en base de datos
4. **Interfaz gráfica**: GUI para facilitar la interacción con el sistema
5. **Autenticación**: Sistema de permisos basado en roles de usuario
6. **Programación de comandos**: Ejecución diferida o periódica de acciones
7. **Integración IoT**: Conexión con dispositivos físicos reales
8. **API REST**: Exposición de servicios para control remoto

---

## Conclusiones

La implementación del patrón Command en el contexto de un sistema de control remoto domótico demuestra:

- La efectividad del patrón para encapsular operaciones como objetos
- La facilidad de extensión del sistema sin modificar código existente
- La importancia de la separación de responsabilidades en el diseño de software
- La aplicabilidad de los patrones de diseño en sistemas del mundo real
- Los beneficios de mantener un historial de operaciones para trazabilidad

Este proyecto ilustra cómo los conceptos teóricos de ingeniería de software se materializan en soluciones prácticas y mantenibles.

---

## Referencias

- Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.
- Freeman, E., & Freeman, E. (2004). *Head First Design Patterns*. O'Reilly Media.
- Martin, R. C. (2017). *Clean Architecture: A Craftsman's Guide to Software Structure and Design*. Prentice Hall.

---

**Fecha de entrega**: Febrero 2026  
**Asignatura**: Diseño Orientado a Servicios Web (DOSW)  
**Institución**: Escuela Colombiana de Ingeniería Julio Garavito
