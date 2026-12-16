package com.Project.Hub_Operacional_Inteligente.domain.model;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
public class User {

    @Id
    @Column(name = "user_id", nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID userId;

    @Column(name = "user_name", nullable = false, unique = true)
    private String userName;

    //ver password_hash depois

    @Column(unique = true, nullable = false)
    @Email(message = "Email should be valid")
    private String email;

    @Column(name = "cell_phone", nullable = false, unique = true)
    private String cellPhone;

    @Column(name = "is_active", nullable = false)
    Boolean isActive;

    @OneToMany(mappedBy = "user", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private List<Task> tasks;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDate createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDate updatedAt;

    private User addTask(User user, Task task){
        user.getTasks().add(task);
        return user;
    }

    private User removeTask(User user, Task task){
        user.getTasks().remove(task);
        return user;
    }

    private int countActiveTasks(User user){
        return (int) user.tasks.stream().filter((tasks) -> tasks.getIsActive() == true).count();
    }

    private int countInactiveTasks(User user){
        return (int) user.tasks.stream().filter((tasks) -> tasks.getIsActive() == false).count();
    }

    private int countPendingTasks(User user){
        return (int) user.tasks.stream().filter((tasks) -> tasks.getStatus() == TaskStatus.PENDING).count();
    }

    private int countInProgressTasks(User user){
        return (int) user.tasks.stream().filter((tasks) -> tasks.getStatus() == TaskStatus.IN_PROGRESS).count();
    }

    private int countCompletedTasks(User user){
        return (int) user.tasks.stream().filter((tasks) -> tasks.getStatus() == TaskStatus.COMPLETED).count();
    }
}
