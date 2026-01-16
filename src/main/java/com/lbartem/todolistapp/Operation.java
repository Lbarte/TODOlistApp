package com.lbartem.todolistapp;

import java.util.ArrayList;
import java.util.List;

public class Operation {

    private List<String> tasks = new ArrayList<String>();

    private String task;

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
        this.tasks.add(task);
    }

    public List<String> getTasks() {
        return tasks;
    }

    public void setTasks(List<String> tasks) {
        this.tasks = tasks;
    }

    public Operation(List<String> tasksLocal) {
        if(tasksLocal != null) {
            if (!tasksLocal.isEmpty()) {
                this.tasks.addAll(tasksLocal);
            }
        }
    }
}
