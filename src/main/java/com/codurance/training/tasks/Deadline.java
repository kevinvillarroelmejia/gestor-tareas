package com.codurance.training.tasks;

import java.time.LocalDate;

public final class Deadline {
    private final LocalDate date;

    // Crea una fecha limite a partir de un texto yyyy-MM-dd
    public Deadline(String text) {
        this.date = LocalDate.parse(text);
    }

    // Texto de la fecha para mostrarla
    @Override
    public String toString() {
        return date.toString();
    }
}