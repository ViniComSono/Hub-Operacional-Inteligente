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
import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@EntityListeners(AuditingEntityListener.class)
public class SubTask {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    @Column(name = "sub_task_id", nullable = false, unique = true)
    private UUID subTaskId;

    @Column(name = "sub_task_name", nullable = false)
    private String subTaskName;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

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


    private void validatePriority(SubTask subTask) {
        if (subTask.getPriority() == null)
            throw new IllegalArgumentException("Priority cannot be null");
    }

    private void validateStatus(SubTask subTask) {
        if(subTask.isActive == true) {
            if(subTask.getDueDate().isAfter(LocalDate.now()))
                subTask.setStatus(TaskStatus.PENDING);
            else
                subTask.setStatus(TaskStatus.IN_PROGRESS);
        }else
            subTask.setStatus(TaskStatus.CANCELLED);
    }

    private void validateTask(SubTask subTask) {
        if(subTask.getTask() == null)
            throw new IllegalArgumentException("SubTask must be associated with a Task");
        else if(subTask.getTask().getStatus() == TaskStatus.CANCELLED)
            subTask.setStatus(TaskStatus.CANCELLED);
    }
}
