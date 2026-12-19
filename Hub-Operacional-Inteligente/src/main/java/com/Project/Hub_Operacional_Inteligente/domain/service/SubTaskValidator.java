package com.Project.Hub_Operacional_Inteligente.domain.service;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import org.springframework.stereotype.Component;

@Component
public class SubTaskValidator{
    private TaskStatusUpdateService taskStatusUpdateService;

    public void validatePriority(SubTask subTask) {
        if (subTask.getPriority() == null)
            subTask.setPriority(TaskPriority.MEDIUM);
    }

    public void validateTask(SubTask subTask) {
        if(subTask.getTask() == null)
            throw new IllegalArgumentException("SubTask must be associated with a Task");
    }
}
