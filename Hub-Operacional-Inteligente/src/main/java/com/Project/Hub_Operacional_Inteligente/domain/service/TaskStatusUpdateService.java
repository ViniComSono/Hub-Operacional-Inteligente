package com.Project.Hub_Operacional_Inteligente.domain.service;

import com.Project.Hub_Operacional_Inteligente.domain.enums.SubTaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.SubTaskRepository;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@AllArgsConstructor
@Service
public class TaskStatusUpdateService {
    private final TaskRepository taskRepository;
    private final SubTaskRepository subTaskRepository;
    private final TaskValidator taskValidator;
    private final SubTaskValidator subTaskValidator;

    @Transactional
    public void updateTask(Task task) {
        if(task.getIsActive()){
            if(task.getStatus() == TaskStatus.COMPLETED)
                return;
            else if(task.getDueDate().isAfter(LocalDate.now()) || task.getDueDate().isEqual(LocalDate.now())){
                boolean hasSubTaskDone = task.getSubTasks().stream().map(status -> status.getStatus())
                        .anyMatch(status -> status == SubTaskStatus.DONE);
                if(hasSubTaskDone)
                    task.setStatus(TaskStatus.IN_PROGRESS);
                else
                    task.setStatus(TaskStatus.PENDING);
                return;
            }else{
                task.setStatus(TaskStatus.OVERDUE);
                return;
            }
        }else{
            task.setStatus(TaskStatus.CANCELLED);
            return;
        }
    }

    @Transactional
    public void updateSubTasks(SubTask subTasks) {
        if(subTasks.getIsActive())
            if(subTasks.getStatus() == SubTaskStatus.DONE)
                return;
            else if(subTasks.getDueDate().isAfter(LocalDate.now()) || subTasks.getDueDate().isEqual(LocalDate.now())){
                subTasks.setStatus(SubTaskStatus.OPEN);
                return;
            }else{
                subTasks.setStatus(SubTaskStatus.LATE);
                return;
        }else
            return;
    }
}
