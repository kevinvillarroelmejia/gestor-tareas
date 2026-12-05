package com.codurance.training.tasks;

public final class TaskId {
    private final String value;

    // Crea un ID de tarea
    // Crea un ID de tarea formado solo por letras y numeros
    public TaskId(String value) {
        if (!value.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("Invalid ID \"" + value + "\". Only letters and numbers are allowed.");
        }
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