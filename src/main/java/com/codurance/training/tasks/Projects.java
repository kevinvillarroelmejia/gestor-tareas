package com.codurance.training.tasks;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    // Anade una tarea nueva a un proyecto existente
    public void addTask(ProjectName name, TaskDescription description) {
        projects.get(name).add(new Task(nextId(), description));
    }

    // Busca una tarea por su ID
    public Optional<Task> find(TaskId id) {
        return projects.values().stream()
                .flatMap(List::stream)
                .filter(task -> task.hasId(id))
                .findFirst();
    }

    // Envia todos los proyectos y tareas al impresor
    public void printOn(ProjectsPrinter printer) {
        for (Map.Entry<ProjectName, List<Task>> project : projects.entrySet()) {
            printer.startProject(project.getKey());
            for (Task task : project.getValue()) {
                printer.task(task.toRecord());
            }
            printer.endProject();
        }
    }

    // Genera el siguiente ID secuencial
    private TaskId nextId() {
        return new TaskId(String.valueOf(++lastId));
    }
}