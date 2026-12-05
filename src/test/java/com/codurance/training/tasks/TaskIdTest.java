package com.codurance.training.tasks;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TaskIdTest {
    // Comprueba que acepta letras y numeros
    @Test
    public void aceptaAlfanumericos() {
        assertThat(new TaskId("abc123").toString(), is("abc123"));
    }

    // Comprueba que rechaza espacios
    @Test(expected = IllegalArgumentException.class)
    public void rechazaEspacios() {
        new TaskId("a b");
    }

    // Comprueba que rechaza caracteres especiales
    @Test(expected = IllegalArgumentException.class)
    public void rechazaCaracteresEspeciales() {
        new TaskId("a_1");
    }
}