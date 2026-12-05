package com.codurance.training.tasks;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.time.LocalDate;
import org.junit.Test;

import static java.lang.System.lineSeparator;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class ApplicationTest {
    private static final String PROMPT = "> ";

    // Comprueba que help muestra la lista de comandos
    @Test
    public void helpMuestraLosComandos() {
        String salida = ejecutar("help");

        assertThat(salida, is(PROMPT + lineas(
                "Commands:",
                "  view by date",
                "  view by deadline",
                "  view by project",
                "  today",
                "  add project <project name>",
                "  add task <project name> [id:<ID>] <task description>",
                "  check <task ID>",
                "  uncheck <task ID>",
                "  deadline <task ID> <yyyy-MM-dd>",
                "  delete <task ID>",
                "") + PROMPT));
    }

    // Comprueba que view by project lista los proyectos y sus tareas
    @Test
    public void viewByProjectListaProyectosYTareas() {
        String salida = ejecutar(
                "add project secrets",
                "add task secrets Eat more donuts.",
                "add task secrets Destroy all humans.",
                "view by project");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + PROMPT + lineas(
                "secrets",
                "    [ ] 1: Eat more donuts.",
                "    [ ] 2: Destroy all humans.",
                "") + PROMPT));
    }

    // Comprueba que check y uncheck cambian el estado de una tarea
    @Test
    public void checkYUncheckCambianElEstado() {
        String salida = ejecutar(
                "add project training",
                "add task training SOLID",
                "add task training TDD",
                "check 1",
                "check 2",
                "uncheck 2",
                "view by project");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + lineas(
                "training",
                "    [x] 1: SOLID",
                "    [ ] 2: TDD",
                "") + PROMPT));
    }

    // Comprueba el mensaje al crear una tarea en un proyecto inexistente
    @Test
    public void avisaSiElProyectoNoExiste() {
        String salida = ejecutar("add task nada Probar");

        assertThat(salida, is(PROMPT + lineas("Could not find a project with the name \"nada\".") + PROMPT));
    }

    // Comprueba el mensaje al marcar una tarea inexistente
    @Test
    public void avisaSiLaTareaNoExiste() {
        String salida = ejecutar("check 9");

        assertThat(salida, is(PROMPT + lineas("Could not find a task with an ID of 9.") + PROMPT));
    }

    // Comprueba el mensaje ante un comando desconocido
    @Test
    public void avisaSiElComandoNoExiste() {
        String salida = ejecutar("bailar");

        assertThat(salida, is(PROMPT + lineas("I don't know what the command \"bailar\" is.") + PROMPT));
    }

    // Comprueba que deadline avisa si la fecha no es valida
    @Test
    public void avisaSiLaFechaNoEsValida() {
        String salida = ejecutar(
                "add project training",
                "add task training SOLID",
                "deadline 1 manana");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT
                + lineas("Invalid date \"manana\". Use the format yyyy-MM-dd.") + PROMPT));
    }

    // Comprueba que deadline avisa si la tarea no existe
    @Test
    public void deadlineAvisaSiLaTareaNoExiste() {
        String salida = ejecutar("deadline 9 2026-12-31");

        assertThat(salida, is(PROMPT + lineas("Could not find a task with an ID of 9.") + PROMPT));
    }

    // Comprueba que today solo muestra las tareas pendientes que vencen hoy
    @Test
    public void todayMuestraLasPendientesDeHoy() {
        String hoy = LocalDate.now().toString();
        String manana = LocalDate.now().plusDays(1).toString();

        String salida = ejecutar(
                "add project training",
                "add task training SOLID",
                "add task training TDD",
                "add task training DDD",
                "deadline 1 " + hoy,
                "deadline 2 " + manana,
                "deadline 3 " + hoy,
                "check 3",
                "today");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + lineas(
                "training",
                "    [ ] 1: SOLID",
                "") + PROMPT));
    }

    // Comprueba que se puede crear y marcar una tarea con ID propio
    @Test
    public void permiteIdPersonalizado() {
        String salida = ejecutar(
                "add project training",
                "add task training id:abc1 SOLID",
                "check abc1",
                "view by project");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + PROMPT + lineas(
                "training",
                "    [x] abc1: SOLID",
                "") + PROMPT));
    }

    // Comprueba que se rechaza un ID con caracteres especiales
    @Test
    public void rechazaIdConCaracteresEspeciales() {
        String salida = ejecutar(
                "add project training",
                "add task training id:a-1 SOLID");

        assertThat(salida, is(PROMPT + PROMPT
                + lineas("Invalid ID \"a-1\". Only letters and numbers are allowed.") + PROMPT));
    }

    // Comprueba que no se repiten ID y que el automatico salta los usados
    @Test
    public void noRepiteId() {
        String salida = ejecutar(
                "add project training",
                "add task training id:1 SOLID",
                "add task training id:1 TDD",
                "add task training DDD",
                "view by project");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT
                + lineas("There is already a task with the ID \"1\".") + PROMPT + PROMPT + lineas(
                "training",
                "    [ ] 1: SOLID",
                "    [ ] 2: DDD",
                "") + PROMPT));
    }

    // Comprueba que delete elimina la tarea
    @Test
    public void deleteEliminaLaTarea() {
        String salida = ejecutar(
                "add project training",
                "add task training SOLID",
                "add task training TDD",
                "delete 1",
                "view by project");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + lineas(
                "training",
                "    [ ] 2: TDD",
                "") + PROMPT));
    }

    // Comprueba que delete avisa si la tarea no existe
    @Test
    public void deleteAvisaSiLaTareaNoExiste() {
        String salida = ejecutar("delete 9");

        assertThat(salida, is(PROMPT + lineas("Could not find a task with an ID of 9.") + PROMPT));
    }

    // Comprueba que view by date agrupa por fecha de creacion
    @Test
    public void viewByDateAgrupaPorFechaDeCreacion() {
        String salida = ejecutar(
                "add project training",
                "add task training SOLID",
                "view by date");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + lineas(
                LocalDate.now().toString(),
                "    [ ] 1: SOLID",
                "") + PROMPT));
    }

    // Comprueba que view by deadline ordena por fecha limite
    @Test
    public void viewByDeadlineOrdenaPorFechaLimite() {
        String salida = ejecutar(
                "add project training",
                "add task training SOLID",
                "add task training TDD",
                "add task training DDD",
                "deadline 2 2026-12-31",
                "deadline 3 2026-12-01",
                "view by deadline");

        assertThat(salida, is(PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + PROMPT + lineas(
                "2026-12-01",
                "    [ ] 3: DDD",
                "",
                "2026-12-31",
                "    [ ] 2: TDD",
                "",
                "No deadline",
                "    [ ] 1: SOLID",
                "") + PROMPT));
    }

    // Ejecuta la aplicacion con los comandos dados y devuelve lo que imprime
    private String ejecutar(String... comandos) {
        String entrada = lineas(comandos) + lineas("quit");
        StringWriter salida = new StringWriter();

        new TaskList(new BufferedReader(new StringReader(entrada)), new PrintWriter(salida)).run();

        return salida.toString();
    }

    // Une los textos poniendo un salto de linea despues de cada uno
    private String lineas(String... textos) {
        StringBuilder resultado = new StringBuilder();
        for (String texto : textos) {
            resultado.append(texto).append(lineSeparator());
        }
        return resultado.toString();
    }
}