package com.tasks.app.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tasks.app.DTO.TaskRequestDTO;
import com.tasks.app.Response.Response;
import com.tasks.app.Service.TaskService;

@RestController
@RequestMapping(path = "api/v1")
@CrossOrigin("*")
public class TaskController {
    
    @Autowired
    private TaskService service;

    @GetMapping(value = "/tasks")
    public ResponseEntity<?> showAllTasks() {
        Response respuesta = service.showAllTasks();

        Integer status = respuesta.getStatus();

        if (status.equals(404)) {
            return new ResponseEntity<Response>(respuesta, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<Response>(respuesta, HttpStatus.ACCEPTED);
        }
    }

    @GetMapping(value = "/task/{id}")
    public ResponseEntity<?> findTask(@PathVariable("id") Long id) {
        Response respuesta = service.findTask(id);

        Integer status = respuesta.getStatus();

        if (status.equals(404)) {
            return new ResponseEntity<Response>(respuesta, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<Response>(respuesta, HttpStatus.ACCEPTED);
        }
    }

    @PostMapping(value = "/task")
    public ResponseEntity<?> saveTask(@RequestBody TaskRequestDTO task) {
        return new ResponseEntity<Response>(service.saveTask(task), HttpStatus.CREATED);
    }

    @PostMapping(value = "/task/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable("id") Long id) {
        return new ResponseEntity<Response>(service.deleteTask(id), HttpStatus.ACCEPTED);
    }
}
