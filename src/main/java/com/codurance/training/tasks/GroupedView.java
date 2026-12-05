package com.codurance.training.tasks;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class GroupedView implements TaskView, ProjectsPrinter {
    private final Map<String, List<TaskRecord>> groups = new TreeMap<>();
    private final PrintWriter out;

    // Crea una vista agrupada que escribe en la salida dada
    protected GroupedView(PrintWriter out) {
        this.out = out;
    }

    // Indica en que grupo va cada tarea
    protected abstract String groupOf(TaskRecord task);

    // Agrupa todas las tareas y muestra los grupos en orden
    @Override
    public void show(Projects projects) {
        groups.clear();
        projects.printOn(this);
        ProjectsPrinter printer = new ConsoleProjectsPrinter(out);
        for (Map.Entry<String, List<TaskRecord>> group : groups.entrySet()) {
            out.println(group.getKey());
            for (TaskRecord task : group.getValue()) {
                printer.task(task);
            }
            printer.endProject();
        }
    }

    // No necesita hacer nada al empezar un proyecto
    @Override
    public void startProject(ProjectName name) {
    }

    // Guarda la tarea en su grupo
    @Override
    public void task(TaskRecord task) {
        String key = groupOf(task);
        if (!groups.containsKey(key)) {
            groups.put(key, new ArrayList<TaskRecord>());
        }
        groups.get(key).add(task);
    }

    // No necesita hacer nada al terminar un proyecto
    @Override
    public void endProject() {
    }
}