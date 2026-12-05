package com.codurance.training.tasks;

public final class TaskRecord {
    private final String id;
    private final String description;
    private final boolean done;
    private final String deadline;
    private final String created;

    // Crea un registro con los datos de una tarea
    public TaskRecord(String id, String description, boolean done, String deadline, String created) {
        this.id = id;
        this.description = description;
        this.done = done;
        this.deadline = deadline;
        this.created = created;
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

    // Devuelve la fecha limite o texto vacio
    public String deadline() {
        return deadline;
    }

    // Devuelve la fecha de creacion
    public String created() {
        return created;
    }
}