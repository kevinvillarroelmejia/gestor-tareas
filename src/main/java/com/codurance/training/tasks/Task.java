package com.codurance.training.tasks;

import java.time.LocalDate;
import java.util.Objects;

public final class Task {
    private final TaskId id;
    private final TaskDescription description;
    private final LocalDate created = LocalDate.now();
    private boolean done;
    private Deadline deadline;

    // Crea una tarea pendiente
    public Task(TaskId id, TaskDescription description) {
        this.id = id;
        this.description = description;
    }

    // Indica si la tarea tiene ese ID
    public boolean hasId(TaskId other) {
        return id.equals(other);
    }

    // Marca la tarea como hecha
    public void check() {
        done = true;
    }

    // Marca la tarea como pendiente
    public void uncheck() {
        done = false;
    }

    // Asigna una fecha limite a la tarea
    public void assign(Deadline newDeadline) {
        deadline = newDeadline;
    }
    // Indica si esta pendiente y vence ese dia
    public boolean isPendingOn(LocalDate day) {
        return !done && deadline != null && deadline.isOn(day);
    }

    // Devuelve una copia de los datos para mostrarlos
    public TaskRecord toRecord() {
        return new TaskRecord(id.toString(), description.toString(), done,
                Objects.toString(deadline, ""), created.toString());
    }
}