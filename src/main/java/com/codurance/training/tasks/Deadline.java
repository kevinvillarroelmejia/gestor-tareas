package com.codurance.training.tasks;

import java.time.LocalDate;

public final class Deadline {
    private final LocalDate date;

    // Crea una fecha limite a partir de un texto yyyy-MM-dd
    public Deadline(String text) {
        this.date = LocalDate.parse(text);
    }

    // Indica si la fecha limite cae en ese dia
    public boolean isOn(LocalDate day) {
        return date.equals(day);
    }

    // Texto de la fecha para mostrarla
    @Override
    public String toString() {
        return date.toString();
    }
}