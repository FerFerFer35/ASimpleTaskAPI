package com.tasks.app.Service;

import com.tasks.app.DTO.TaskRequestDTO;
import com.tasks.app.Response.Response;

public interface TaskMethods {
    public Response saveTask(TaskRequestDTO task);

    public Response updateTask(Long id, TaskRequestDTO task);

    public Response findTask(Long id);

    public Response deleteTask(Long id);

    public Response showAllTasks();
}
