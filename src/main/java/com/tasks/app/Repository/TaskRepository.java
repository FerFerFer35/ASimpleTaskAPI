package com.tasks.app.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tasks.app.Entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>{
    
}
