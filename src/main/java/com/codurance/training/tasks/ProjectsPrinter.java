package com.codurance.training.tasks;

public interface ProjectsPrinter {
    // Empieza a mostrar un proyecto
    void startProject(ProjectName name);

    // Muestra una tarea
    void task(TaskRecord task);

    // Termina de mostrar un proyecto
    void endProject();
}