package com.codurance.training.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class Projects {
    private final Map<ProjectName, List<Task>> projects = new LinkedHashMap<>();
    private long lastId = 0;

    // Crea un proyecto vacio
    public void add(ProjectName name) {
        projects.put(name, new ArrayList<Task>());
    }

    // Indica si existe el proyecto
    public boolean contains(ProjectName name) {
        return projects.containsKey(name);
    }

    // Anade una tarea con ID automatico - sobrecargaa
    public void addTask(ProjectName name, TaskDescription description) {
        addTask(name, nextId(), description);
    }

    // Anade una tarea con el ID indicado
    public void addTask(ProjectName name, TaskId id, TaskDescription description) {
        projects.get(name).add(new Task(id, description));
    }

    // Busca una tarea por su ID
    public Optional<Task> find(TaskId id) {
        return projects.values().stream()
                .flatMap(List::stream)
                .filter(task -> task.hasId(id))
                .findFirst();
    }

    // Elimina la tarea con ese ID
    public void delete(TaskId id) {
        projects.values().forEach(tasks -> tasks.removeIf(task -> task.hasId(id)));
    }

    // Envia todos los proyectos y tareas al impresor
    public void printOn(ProjectsPrinter printer) {
        for (Map.Entry<ProjectName, List<Task>> project : projects.entrySet()) {
            print(project.getKey(), project.getValue(), printer);
        }
    }

    // Envia al impresor las tareas pendientes que vencen ese dia
    public void printPendingOn(LocalDate day, ProjectsPrinter printer) {
        for (Map.Entry<ProjectName, List<Task>> project : projects.entrySet()) {
            List<Task> due = project.getValue().stream()
                    .filter(task -> task.isPendingOn(day))
                    .collect(Collectors.toList());
            if (!due.isEmpty()) {
                print(project.getKey(), due, printer);
            }
        }
    }

    // Envia al impresor un proyecto con las tareas indicadas
    private void print(ProjectName name, List<Task> tasks, ProjectsPrinter printer) {
        printer.startProject(name);
        for (Task task : tasks) {
            printer.task(task.toRecord());
        }
        printer.endProject();
    }

    // Genera el siguiente ID secuencial que no este usado
    private TaskId nextId() {
        TaskId id = new TaskId(String.valueOf(++lastId));
        while (find(id).isPresent()) {
            id = new TaskId(String.valueOf(++lastId));
        }
        return id;
    }
}