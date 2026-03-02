package com.skillforge.skillgap_analyzer.service;

import com.skillforge.skillgap_analyzer.entity.*;
import com.skillforge.skillgap_analyzer.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final CodingTaskRepository taskRepo;
    private final UserCoinsRepository coinsRepo;
    private final UserTaskProgressRepository progressRepo;

    public TaskServiceImpl(
            CodingTaskRepository taskRepo,
            UserCoinsRepository coinsRepo,
            UserTaskProgressRepository progressRepo
    ) {
        this.taskRepo = taskRepo;
        this.coinsRepo = coinsRepo;
        this.progressRepo = progressRepo;
    }

    @Override
    public List<CodingTask> getTasks(String difficulty) {
        return taskRepo.findByDifficulty(difficulty);
    }

    @Override
    public String submitTask(Long userId, Long taskId, String answer) {

        CodingTask task = taskRepo.findById(taskId)
                .orElseThrow();

        if (progressRepo.existsByUserIdAndTaskId(userId, taskId)) {
            return "Task already completed";
        }

        if (!task.getSolution().trim()
                .equalsIgnoreCase(answer.trim())) {
            return "Wrong Answer ❌";
        }

        UserTaskProgress progress = new UserTaskProgress();
        progress.setUserId(userId);
        progress.setTaskId(taskId);
        progress.setStatus("COMPLETED");
        progress.setCompletedAt(LocalDateTime.now());
        progressRepo.save(progress);

        UserCoins coins = coinsRepo
                .findByUserId(userId)
                .orElseGet(() -> {
                    UserCoins uc = new UserCoins();
                    uc.setUserId(userId);
                    uc.setTotalCoins(0);
                    uc.setLevel(1);
                    return uc;
                });

        coins.setTotalCoins(
                coins.getTotalCoins() + task.getCoinReward()
        );

        int total = coins.getTotalCoins();

        if (total > 500) coins.setLevel(4);
        else if (total > 250) coins.setLevel(3);
        else if (total > 100) coins.setLevel(2);

        coinsRepo.save(coins);

        return "Correct ✅ +" + task.getCoinReward() + " coins";
    }
}