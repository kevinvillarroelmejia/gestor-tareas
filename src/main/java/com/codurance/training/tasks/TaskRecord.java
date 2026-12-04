package com.codurance.training.tasks;

public final class TaskRecord {
    private final String id;
    private final String description;
    private final boolean done;

    // Crea un registro con los datos de una tarea
    public TaskRecord(String id, String description, boolean done) {
        this.id = id;
        this.description = description;
        this.done = done;
    }

    // Devuelve el ID
    public String id() {
        return id;
    }

    // Devuelve la descripcion
    public String description() {
        return description;
    }

    // Indica si esta hecha
    public boolean done() {
        return done;
    }
}