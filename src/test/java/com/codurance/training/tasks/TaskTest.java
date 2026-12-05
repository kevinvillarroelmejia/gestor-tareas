package com.codurance.training.tasks;

import org.junit.Test;
import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class TaskTest {
    // Comprueba que solo vence una tarea pendiente en su fecha limite
    @Test
    public void venceSoloSiEstaPendienteEseDia() {
        Task task = new Task(new TaskId("1"), new TaskDescription("SOLID"));
        task.assign(new Deadline("2026-12-31"));

        assertThat(task.isPendingOn(LocalDate.of(2026, 12, 31)), is(true));
        assertThat(task.isPendingOn(LocalDate.of(2026, 12, 30)), is(false));

        task.check();
        assertThat(task.isPendingOn(LocalDate.of(2026, 12, 31)), is(false));
    }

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