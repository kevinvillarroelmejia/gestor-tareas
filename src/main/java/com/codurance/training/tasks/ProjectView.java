package com.codurance.training.tasks;

import java.io.PrintWriter;

public final class ProjectView implements TaskView {
    private final PrintWriter out;

    // Crea la vista por proyecto
    public ProjectView(PrintWriter out) {
        this.out = out;
    }

    // Muestra las tareas agrupadas por proyecto
    @Override
    public void show(Projects projects) {
        projects.printOn(new ConsoleProjectsPrinter(out));
    }
}