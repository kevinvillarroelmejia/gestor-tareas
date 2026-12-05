package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;

public final class TaskList {
    private static final String QUIT = "quit";
    private static final String ID_PREFIX = "id:";

    private final Projects projects = new Projects();
    private final BufferedReader in;
    private final PrintWriter out;

    // Arranca la aplicacion usando la consola real
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        new TaskList(in, out).run();
    }

    // Crea la aplicacion con la entrada y salida que se le pasen
    public TaskList(BufferedReader in, PrintWriter out) {
        this.in = in;
        this.out = out;
    }

    // Lee comandos hasta que se escribe quit
    public void run() {
        while (true) {
            out.print("> ");
            out.flush();
            String command;
            try {
                command = in.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (command.equals(QUIT)) {
                break;
            }
            try {
                execute(command);
            } catch (IllegalArgumentException e) {
                out.println(e.getMessage());
            }
        }
    }

    // Decide que hacer segun el comando
    private void execute(String commandLine) {
        String[] commandRest = commandLine.split(" ", 2);
        String command = commandRest[0];
        switch (command) {
            case "view":
                view(commandRest[1]);
                break;
            case "today":
                today();
                break;
            case "add":
                add(commandRest[1]);
                break;
            case "check":
                check(commandRest[1]);
                break;
            case "uncheck":
                uncheck(commandRest[1]);
                break;
            case "deadline":
                deadline(commandRest[1]);
                break;
            case "delete":
                delete(commandRest[1]);
                break;
            case "help":
                help();
                break;
            default:
                error(command);
                break;
        }
    }

    // Elige la vista segun el criterio pedido
    private void view(String criteria) {
        switch (criteria) {
            case "by date":
                new DateView(out).show(projects);
                break;
            case "by deadline":
                new DeadlineView(out).show(projects);
                break;
            case "by project":
                new ProjectView(out).show(projects);
                break;
            default:
                error("view " + criteria);
                break;
        }
    }

    // Muestra las tareas pendientes que vencen hoy
    private void today() {
        projects.printPendingOn(LocalDate.now(), new ConsoleProjectsPrinter(out));
    }

    // Distingue entre anadir proyecto o tarea
    private void add(String commandLine) {
        String[] subcommandRest = commandLine.split(" ", 2);
        String subcommand = subcommandRest[0];
        if (subcommand.equals("project")) {
            addProject(subcommandRest[1]);
        } else if (subcommand.equals("task")) {
            String[] projectTask = subcommandRest[1].split(" ", 2);
            addTask(projectTask[0], projectTask[1]);
        }
    }

    // Crea un proyecto vacio
    private void addProject(String name) {
        projects.add(new ProjectName(name));
    }

    // Anade una tarea a un proyecto existente
    private void addTask(String project, String description) {
        ProjectName name = new ProjectName(project);
        if (!projects.contains(name)) {
            out.printf("Could not find a project with the name \"%s\".", name);
            out.println();
            return;
        }
        if (description.startsWith(ID_PREFIX)) {
            addTaskWithId(name, description.substring(ID_PREFIX.length()));
        } else {
            projects.addTask(name, new TaskDescription(description));
        }
    }

    // Anade una tarea con un ID elegido por el usuario
    private void addTaskWithId(ProjectName name, String commandLine) {
        String[] idDescription = commandLine.split(" ", 2);
        TaskId id = new TaskId(idDescription[0]);
        if (projects.find(id).isPresent()) {
            out.printf("There is already a task with the ID \"%s\".", id);
            out.println();
            return;
        }
        projects.addTask(name, id, new TaskDescription(idDescription[1]));
    }

    // Marca una tarea como hecha
    private void check(String idString) {
        TaskId id = new TaskId(idString);
        Optional<Task> task = projects.find(id);
        if (task.isPresent()) {
            task.get().check();
        } else {
            taskNotFound(id);
        }
    }

    // Marca una tarea como pendiente
    private void uncheck(String idString) {
        TaskId id = new TaskId(idString);
        Optional<Task> task = projects.find(id);
        if (task.isPresent()) {
            task.get().uncheck();
        } else {
            taskNotFound(id);
        }
    }

    // Asigna una fecha limite a una tarea
    private void deadline(String commandLine) {
        String[] idDate = commandLine.split(" ", 2);
        TaskId id = new TaskId(idDate[0]);
        Optional<Task> task = projects.find(id);
        if (task.isPresent()) {
            assignDeadline(task.get(), idDate[1]);
        } else {
            taskNotFound(id);
        }
    }

    // Asigna la fecha o avisa si el formato no es valido
    private void assignDeadline(Task task, String date) {
        try {
            task.assign(new Deadline(date));
        } catch (DateTimeParseException e) {
            out.printf("Invalid date \"%s\". Use the format yyyy-MM-dd.", date);
            out.println();
        }
    }

    // Elimina la tarea con ese ID
    private void delete(String idString) {
        TaskId id = new TaskId(idString);
        if (projects.find(id).isPresent()) {
            projects.delete(id);
        } else {
            taskNotFound(id);
        }
    }

    // Avisa de que no existe una tarea con ese ID
    private void taskNotFound(TaskId id) {
        out.printf("Could not find a task with an ID of %s.", id);
        out.println();
    }

    // Muestra la lista de comandos
    private void help() {
        out.println("Commands:");
        out.println("  view by date");
        out.println("  view by deadline");
        out.println("  view by project");
        out.println("  today");
        out.println("  add project <project name>");
        out.println("  add task <project name> [id:<ID>] <task description>");
        out.println("  check <task ID>");
        out.println("  uncheck <task ID>");
        out.println("  deadline <task ID> <yyyy-MM-dd>");
        out.println("  delete <task ID>");
        out.println();
    }

    // Avisa de un comando desconocido
    private void error(String command) {
        out.printf("I don't know what the command \"%s\" is.", command);
        out.println();
    }
}