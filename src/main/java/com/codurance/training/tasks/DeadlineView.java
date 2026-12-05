package com.codurance.training.tasks;

import java.io.PrintWriter;

public final class DeadlineView extends GroupedView {
    // Crea la vista por fecha limite
    public DeadlineView(PrintWriter out) {
        super(out);
    }

    // Agrupa por fecha limite, dejando al final las que no tienen
    @Override
    protected String groupOf(TaskRecord task) {
        return task.deadline().isEmpty() ? "No deadline" : task.deadline();
    }
}