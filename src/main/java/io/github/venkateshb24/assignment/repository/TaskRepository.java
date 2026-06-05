package io.github.venkateshb24.assignment.repository;

import io.github.venkateshb24.assignment.model.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Login, Long> {

    // JPQL Query
    @Query("SELECT t FROM Task t WHERE t.completed = true")
    List<Login> getCompletedTasks();

    // Native SQL Query
    @Query(value = "SELECT * FROM task WHERE completed = false",
            nativeQuery = true)
    List<Login> getPendingTasks();
}