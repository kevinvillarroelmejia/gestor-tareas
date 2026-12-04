package com.codurance.training.tasks;

public final class TaskDescription {
    private final String text;

    // Crea la descripcion de una tarea
    public TaskDescription(String text) {
        this.text = text;
    }

    // Texto de la descripcion para mostrarla
    @Override
    public String toString() {
        return text;
    }
}