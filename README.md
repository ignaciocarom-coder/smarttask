## Descripcion
SmartTask es una aplicacion de consola en Java desarrollada como proyecto final del Modulo 4 - Fundamentos de Programacion en Java. En este caso se aplica a un contexto de gestion de inventario para la empresa Emat, permitiendo administrar tareas operativas como revision de stock, reposicion de inventario critico y auditorias de bodega, distinguiendo entre tareas normales y urgentes.

## Como compilar
Desde la raiz del repositorio, ejecutar:

```
javac -d bin -cp junit-platform-console-standalone.jar src/com/smarttask/*.java src/com/smarttask/model/*.java src/com/smarttask/service/*.java test/com/smarttask/service/*.java
```

## Como ejecutar
Ejecutar la clase principal:

```
java -cp bin com.smarttask.Main
```

Para ejecutar las pruebas unitarias:

```
java -jar junit-platform-console-standalone.jar execute -cp bin --scan-classpath
```

El programa mostrara un menu interactivo que permanecera activo hasta seleccionar la opcion 5 (Salir).

## Estructura de clases
- `com.smarttask.Main`: contiene el metodo main y gestiona el menu de consola.
- `com.smarttask.model.Tarea`: clase base con atributos id, nombre y completado.
- `com.smarttask.model.TareaNormal`: hereda de Tarea, representa tareas operativas sin urgencia (ej: revisiones de stock).
- `com.smarttask.model.TareaUrgente`: hereda de Tarea, agrega el atributo diasLimite y el metodo estaVencida() (ej: reposiciones criticas de inventario).
- `com.smarttask.service.Accionable`: interfaz que define las operaciones sobre tareas.
- `com.smarttask.service.GestorTareas`: implementa Accionable, administra la lista de tareas y la asignacion automatica de IDs.

## Enlace al repositorio
https://github.com/ignaciocarom-coder/smarttask.git
