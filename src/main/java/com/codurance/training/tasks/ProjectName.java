package com.codurance.training.tasks;

public final class ProjectName {
    private final String name;

    // Crea el nombre de un proyecto
    public ProjectName(String name) {
        this.name = name;
    }

    // Dos nombres son iguales si tienen el mismo texto
    @Override
    public boolean equals(Object other) {
        return other instanceof ProjectName && name.equals(((ProjectName) other).name);
    }

    // Codigo hash coherente con equals
    @Override
    public int hashCode() {
        return name.hashCode();
    }

    // Texto del nombre para mostrarlo
    @Override
    public String toString() {
        return name;
    }
}