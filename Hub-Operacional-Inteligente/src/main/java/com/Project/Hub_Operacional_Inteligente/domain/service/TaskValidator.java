package com.Project.Hub_Operacional_Inteligente.domain.service;
import com.Project.Hub_Operacional_Inteligente.domain.enums.SubTaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskValidator {
    private TaskStatusUpdateService taskStatusUpdateService;
    public void validatePriority(Task task) {
        if (task.getPriority() == null)
            task.setPriority(TaskPriority.MEDIUM);
    }

    public int subTaskCount(Task task){
        return task.getSubTasks() == null ? 0 : task.getSubTasks().size();
    }

    public int doneSubTaskCount(Task task){
        return (int) task.getSubTasks().stream().filter(subTask -> subTask.getStatus() == SubTaskStatus.DONE).count();
    }

    public int lateSubTaskCount(Task task){
        return (int) task.getSubTasks().stream().filter(subTask -> subTask.getStatus() == SubTaskStatus.LATE).count();
    }

    public int openSubTaskCount(Task task){
        return (int) task.getSubTasks().stream().filter(subTask -> subTask.getStatus() == SubTaskStatus.OPEN).count();
    }
}
