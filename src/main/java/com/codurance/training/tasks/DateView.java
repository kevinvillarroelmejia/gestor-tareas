package com.codurance.training.tasks;

import java.io.PrintWriter;

public final class DateView extends GroupedView {
    // Crea la vista por fecha de creacion
    public DateView(PrintWriter out) {
        super(out);
    }

    // Agrupa por fecha de creacion
    @Override
    protected String groupOf(TaskRecord task) {
        return task.created();
    }
}