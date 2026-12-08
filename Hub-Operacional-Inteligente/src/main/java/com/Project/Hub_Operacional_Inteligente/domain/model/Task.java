package com.Project.Hub_Operacional_Inteligente.domain.model;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Task {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    @Column(name = "task_id", nullable = false, unique = true)
    private UUID taskId;

    @Column(name = "task_name", nullable = false)
    private String taskName;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "task", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private List<SubTask> subTasks;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDate createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDate updatedAt;

    private Task desativeTask(Task task){
        if(task.getIsActive() == true){
            task.setIsActive(false);
            task.setStatus(TaskStatus.CANCELLED);

            task.getSubTasks().stream().forEach(subTask -> {
                subTask.setIsActive(false);
                subTask.setStatus(TaskStatus.CANCELLED);
            });
        }
        return task;
    }

    private Task addSubTask(Task task, SubTask subTask){
        task.getSubTasks().add(subTask);
        return task;
    }

    private Task removeSubTask(Task task, SubTask subTask){
        task.getSubTasks().remove(subTask);
        return task;
    }

    private void validatePriority(Task task) {
        if (task.getPriority() == null)
            throw new IllegalArgumentException("Priority cannot be null");
    }

    private void validateStatus(Task task) {
        if(task.isActive == true) {
            if(task.getDueDate().isAfter(LocalDate.now()))
                task.setStatus(TaskStatus.PENDING);
            else
                task.setStatus(TaskStatus.IN_PROGRESS);
        }else
            task.setStatus(TaskStatus.CANCELLED);
    }

    private int subTaskCount(Task taks){
        return taks.getSubTasks().size();
    }

    private int completedSubTaskCount(Task task){
        return (int) task.getSubTasks().stream().filter(subTask -> subTask.getStatus() == TaskStatus.COMPLETED).count();
    }

    private int pendingSubTaskCount(Task task){
        return (int) task.getSubTasks().stream().filter(subTask -> subTask.getStatus() == TaskStatus.PENDING).count();
    }

    private int inProgressSubTaskCount(Task task){
        return (int) task.getSubTasks().stream().filter(subTask -> subTask.getStatus() == TaskStatus.IN_PROGRESS).count();
    }
}
