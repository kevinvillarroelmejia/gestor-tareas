package com.codurance.training.tasks;

public final class TaskId {
    private final String value;

    // Crea un ID de tarea
    public TaskId(String value) {
        this.value = value;
    }

    // Dos ID son iguales si tienen el mismo valor
    @Override
    public boolean equals(Object other) {
        return other instanceof TaskId && value.equals(((TaskId) other).value);
    }

    // Codigo hash coherente con equals
    @Override
    public int hashCode() {
        return value.hashCode();
    }

    // Texto del ID para mostrarlo
    @Override
    public String toString() {
        return value;
    }
}