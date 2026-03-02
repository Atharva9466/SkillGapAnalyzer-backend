package com.skillforge.skillgap_analyzer.service;

import com.skillforge.skillgap_analyzer.entity.CodingTask;
import java.util.List;

public interface TaskService {

    List<CodingTask> getTasks(String difficulty);

    String submitTask(Long userId, Long taskId, String answer);
}