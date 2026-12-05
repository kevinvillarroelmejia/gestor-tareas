# Gestor de Tareas

Aplicacion de consola en Java para gestionar tareas por proyectos. He partido del proyecto base del profesor, primero lo he refactorizado y despues he anadido las funcionalidades nuevas

## Comandos

| Comando | Que hace |
| --- | --- |
| `add project <nombre>` | Crea un proyecto |
| `add task <proyecto> [id:<ID>] <descripcion>` | Crea una tarea, el ID propio es opcional |
| `check <ID>` | Marca una tarea como hecha |
| `uncheck <ID>` | Desmarca una tarea |
| `deadline <ID> <yyyy-MM-dd>` | Pone fecha limite a una tarea |
| `today` | Muestra las tareas pendientes que vencen hoy |
| `delete <ID>` | Borra una tarea |
| `view by project` | Muestra las tareas por proyecto (sustituye a `show`) |
| `view by date` | Muestra las tareas por fecha de creacion |
| `view by deadline` | Muestra las tareas por fecha limite |
| `help` | Muestra la ayuda |
| `quit` | Sale del programa |

## Modelo de dominio

| Clase | Tipo | Que hace |
| --- | --- | --- |
| `TaskId` | Objeto de valor | Identificador, solo admite letras y numeros |
| `TaskDescription` | Objeto de valor | Descripcion de la tarea |
| `ProjectName` | Objeto de valor | Nombre del proyecto |
| `Deadline` | Objeto de valor | Fecha limite, sabe si cae en un dia concreto |
| `Task` | Entidad | Se identifica por su `TaskId`, controla su estado y su fecha limite |
| `Projects` | Coleccion del dominio | Guarda los proyectos y las tareas y genera los ID |
| `TaskRecord` | DTO | Datos de solo lectura para mostrar una tarea |

## Aislamiento de la infraestructura

- `TaskList` lee los comandos y convierte el texto en objetos de valor
- `ConsoleProjectsPrinter` y las vistas son las que escriben en consola
- `Projects` no conoce la consola, solo usa la interfaz `ProjectsPrinter`
- La entrada y la salida se pasan por el constructor de `TaskList`, asi se puede probar la aplicacion entera

```java
new TaskList(new BufferedReader(new StringReader(entrada)), new PrintWriter(salida)).run();
```

## Decisiones de diseno

- El estado de `Task` esta oculto, solo se cambia con `check`, `uncheck` y `assign`
- Separo las ordenes que cambian datos de las consultas (CQS)
- Para las vistas uso la interfaz `TaskView` y la clase abstracta `GroupedView`, asi se puede anadir una vista nueva sin cambiar las demas (abierto/cerrado)
- Los ID automaticos son consecutivos y se saltan los que ya ha elegido el usuario
- No se permiten dos tareas con el mismo ID
- `hasId`, `contains` e `isPendingOn` devuelven un boolean, los he dejado asi por sencillez

## Pruebas

| Clase de test | Tipo | Que comprueba |
| --- | --- | --- |
| `ApplicationTest` | Sistema | La aplicacion entera, con entrada y salida de texto |
| `TaskTest` | Unidad | Estado y fecha limite de una tarea |
| `TaskIdTest` | Unidad | Validacion de los ID |
| `ProjectsTest` | Unidad | Borrado de tareas |

Se ejecutan con:

```bash
mvn test
```

### Comprobacion final

Las 23 pruebas pasan en verde

`ApplicationTest` (16 pruebas)

![Pruebas de ApplicationTest](img/14-test-application.png)

`TaskTest` (3 pruebas)

![Pruebas de TaskTest](img/15-test-task.png)

`TaskIdTest` (3 pruebas)

![Pruebas de TaskIdTest](img/16-test-taskid.png)

`ProjectsTest` (1 prueba)

![Pruebas de ProjectsTest](img/17-test-projects.png)

## Proceso paso a paso

Primero hice las pruebas de sistema, despues la refactorizacion y por ultimo las funcionalidades, cada una en su commit junto con sus pruebas

### 1. Crear el repositorio

Inicio Git, pongo la rama `main` y enlazo el repositorio de GitHub. El primer commit salio vacio porque la carpeta todavia no tenia el proyecto, asi que lo copie dentro

![Inicio del repositorio](img/01-git-init.png)

### 2. Commit del proyecto base

Anado los archivos del profesor y hago el primer commit

![Commit del proyecto base](img/02-commit-base.png)

### 3. Primer push

Subo la rama `main` a GitHub

![Primer push](img/03-primer-push.png)

### 4. Comprobacion en GitHub

El proyecto base ya aparece en el repositorio

![Repositorio en GitHub](img/04-github.png)

### 5. Archivos controlados por Git

Con `git ls-files` compruebo que archivos se estan guardando

![Listado de archivos](img/05-ls-files.png)

### 6. Revision antes del commit

Con `git status` veo que he modificado `TaskList.java` y que aparece una carpeta `untitled`

![Estado del repositorio](img/06-git-status.png)

### 7. Inyectar la entrada y la salida

Subo el cambio en `TaskList`. Aqui se colo por error la carpeta `untitled`, que borre mas adelante

![Commit para inyectar entrada y salida](img/07-inyectar.png)

### 8. Pruebas de sistema en verde

Las 6 primeras pruebas pasan, asi ya puedo refactorizar con seguridad

![Pruebas de sistema superadas](img/08-tests.png)

### 9. Commit de las pruebas de sistema

![Commit de las pruebas de sistema](img/09-pruebas-sistema.png)

### 10. Refactorizacion

Cree los objetos de valor y la clase `Projects` para quitar la obsesion por los primitivos

### 11. Comando deadline

Anado `Deadline` y `TaskTest`. El push de la captura fallo por un caracter de mas al escribir el comando, lo subi despues

![Commit del comando deadline](img/10-deadline.png)

### 12. Comando today

Muestra las tareas pendientes que vencen hoy

![Commit del comando today](img/11-today.png)

### 13. ID personalizados

El usuario puede elegir el ID con `id:`, solo con letras y numeros

### 14. Comando delete

Permite borrar una tarea, con su prueba en `ProjectsTest`

![Commit del comando delete](img/12-delete.png)

### 15. Vistas

Anado las vistas por fecha, por fecha limite y por proyecto

![Commit de las vistas](img/13-vistas.png)
