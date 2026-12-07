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


    private Task addSubTask(Task task, SubTask subTask){
        task.getSubTasks().add(subTask);
        return task;
    }

    private Task removeSubTask(Task task, SubTask subTask){
        task.getSubTasks().remove(subTask);
        return task;
    }
}
