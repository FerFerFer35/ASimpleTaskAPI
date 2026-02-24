package com.tasks.app.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.tasks.app.DTO.TaskRequestDTO;
import com.tasks.app.Entity.Task;
import com.tasks.app.Repository.TaskRepository;
import com.tasks.app.Response.Response;

@Service
public class TaskService implements TaskMethods {

    @Autowired
    TaskRepository repository;

    @Override
    public Response deleteTask(Long id) {
        Task task = repository.findById(id).orElse(null);

        if (task.equals(null)) {
            return new Response("Task for delete not found", id, 404);
        } else {
            task.setDeletedAt(LocalDateTime.now());
            repository.save(task);

            return new Response("Soft delete aplicado.", task, 200);
        }
    }

    @Override
    public Response saveTask(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setText(dto.getText());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setDueTime(dto.getDueTime());

        repository.save(task);

        return new Response("Tarea guardada.", task, 201);
    }

    @Override
    public Response updateTask(Long id, TaskRequestDTO dto) {
        Task task = repository.findById(id).orElse(null);
        
        task.setTitle(dto.getTitle());
        task.setText(dto.getText());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setDueTime(dto.getDueTime());
        task.setUpdatedAt(LocalDateTime.now());

        repository.save(task);

        return new Response("Tarea actualizada.", task, 200);
    }

    @Cacheable("tasks")
    @Override
    public Response showAllTasks() {
        var tasks = repository.findAll();

        if (tasks.isEmpty()) {
            return new Response("Lista de tareas vacia.", "[]", 404);
        } else {
            return new Response("Lista de tareas.", tasks, 200);
        }
    }

    @Override
    public Response findTask(Long id) {
        var task = repository.findById(id);

        if (task.isEmpty()) {
            return new Response("Tarea con el id " + id + " no encontrada.", id, 404);
        } else {
            return new Response("Tarea: ", task, 200);
        }
    }
    
}
