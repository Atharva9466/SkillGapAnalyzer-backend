package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.CodingTask;
import com.skillforge.skillgap_analyzer.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/{difficulty}")
    public List<CodingTask> getTasks(
            @PathVariable String difficulty
    ) {
        return taskService.getTasks(difficulty);
    }
}