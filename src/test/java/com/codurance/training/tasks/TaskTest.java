package com.codurance.training.tasks;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TaskTest {
    // Comprueba que una tarea se puede marcar y desmarcar
    @Test
    public void checkYUncheck() {
        Task task = new Task(new TaskId("1"), new TaskDescription("SOLID"));

        task.check();
        assertThat(task.toRecord().done(), is(true));

        task.uncheck();
        assertThat(task.toRecord().done(), is(false));
    }

    // Comprueba que se puede asignar una fecha limite
    @Test
    public void asignaFechaLimite() {
        Task task = new Task(new TaskId("1"), new TaskDescription("SOLID"));

        task.assign(new Deadline("2026-12-31"));

        assertThat(task.toRecord().deadline(), is("2026-12-31"));
    }
}