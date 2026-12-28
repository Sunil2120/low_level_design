package domain.strategy;

import java.util.List;

import domain.Task;

public interface TaskSortingStrategy {
    List<Task> sort(List<Task> tasks);

    String getStrategyName();
}