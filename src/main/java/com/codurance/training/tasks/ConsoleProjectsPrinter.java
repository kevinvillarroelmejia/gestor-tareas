package com.codurance.training.tasks;

import java.io.PrintWriter;

public final class ConsoleProjectsPrinter implements ProjectsPrinter {
    private final PrintWriter out;

    // Crea un impresor que escribe en la salida dada
    public ConsoleProjectsPrinter(PrintWriter out) {
        this.out = out;
    }

    // Escribe el nombre del proyecto
    @Override
    public void startProject(ProjectName name) {
        out.println(name);
    }

    // Escribe una tarea con su estado
    @Override
    public void task(TaskRecord task) {
        out.printf("    [%c] %s: %s%n", (task.done() ? 'x' : ' '), task.id(), task.description());
    }

    // Deja una linea en blanco tras el proyecto
    @Override
    public void endProject() {
        out.println();
    }
}