package com.codurance.training.tasks;

import org.junit.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public final class ProjectsTest {
    // Comprueba que se puede eliminar una tarea
    @Test
    public void eliminaUnaTarea() {
        Projects projects = new Projects();
        ProjectName name = new ProjectName("training");
        projects.add(name);
        projects.addTask(name, new TaskId("abc1"), new TaskDescription("SOLID"));

        projects.delete(new TaskId("abc1"));

        assertThat(projects.find(new TaskId("abc1")).isPresent(), is(false));
    }
}