package com.Project.Hub_Operacional_Inteligente.domain.service;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaskStatusValidatorTests {
    private final TaskValidator taskValidator = new TaskValidator();
    private final SubTaskValidator subTaskValidator = new SubTaskValidator();

    @Test
    void futureDueDateKeepsActiveTaskPending() {
        Task task = task(true, TaskStatus.OVERDUE, LocalDate.now().plusDays(1));

        taskValidator.validateStatus(task, List.of());

        assertEquals(TaskStatus.PENDING, task.getStatus());
    }

    @Test
    void pastDueDateMarksActiveTaskOverdue() {
        Task task = task(true, TaskStatus.PENDING, LocalDate.now().minusDays(1));

        taskValidator.validateStatus(task, List.of());

        assertEquals(TaskStatus.OVERDUE, task.getStatus());
    }

    @Test
    void allCompletedSubTasksCompleteTheirTask() {
        Task task = task(true, TaskStatus.PENDING, LocalDate.now().plusDays(1));
        SubTask completedSubTask = subTask(task, true, TaskStatus.COMPLETED, LocalDate.now().plusDays(1));

        taskValidator.validateStatus(task, List.of(completedSubTask));

        assertEquals(TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    void futureDueDateKeepsActiveSubTaskPending() {
        Task parentTask = task(true, TaskStatus.PENDING, LocalDate.now().plusDays(1));
        SubTask subTask = subTask(parentTask, true, TaskStatus.OVERDUE, LocalDate.now().plusDays(1));

        subTaskValidator.validateStatus(subTask);

        assertEquals(TaskStatus.PENDING, subTask.getStatus());
    }

    @Test
    void inactiveParentCancelsItsSubTask() {
        Task parentTask = task(false, TaskStatus.CANCELLED, LocalDate.now().plusDays(1));
        SubTask subTask = subTask(parentTask, true, TaskStatus.PENDING, LocalDate.now().plusDays(1));

        subTaskValidator.validateStatus(subTask);

        assertEquals(TaskStatus.CANCELLED, subTask.getStatus());
    }

    private Task task(boolean active, TaskStatus status, LocalDate dueDate) {
        Task task = new Task();
        task.setIsActive(active);
        task.setStatus(status);
        task.setDueDate(dueDate);
        task.setSubTasks(List.of());
        return task;
    }

    private SubTask subTask(Task task, boolean active, TaskStatus status, LocalDate dueDate) {
        SubTask subTask = new SubTask();
        subTask.setTask(task);
        subTask.setIsActive(active);
        subTask.setStatus(status);
        subTask.setDueDate(dueDate);
        return subTask;
    }
}
