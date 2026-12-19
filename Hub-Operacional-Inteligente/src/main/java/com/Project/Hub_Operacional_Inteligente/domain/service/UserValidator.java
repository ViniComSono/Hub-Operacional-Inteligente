package com.Project.Hub_Operacional_Inteligente.domain.service;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import java.util.Objects;

@Component
public class UserValidator{
    public void validateUserName(String currentUserName, boolean exists) {
        if (exists)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already registered.");
    }

    public void validateEmail(String currentEmail, boolean exists) {
        if (exists)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered in the system.");
    }

    public void validateCellPhone(String currentCellPhone, boolean exists) {
        if (exists)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number is already registered in the system.");
    }

    public void validateUserName(String originUserName, String currentUserName, boolean exists) {
        if (!Objects.equals(originUserName, currentUserName) && exists)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already registered.");
    }

    public void validateEmail(String originEmail, String currentEmail, boolean exists) {
        if (!Objects.equals(originEmail, currentEmail) && exists)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered in the system.");
    }

    public void validateCellPhone(String originCellPhone, String currentCellPhone, boolean exists) {
        if (!Objects.equals(originCellPhone, currentCellPhone) && exists)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number is already registered in the system.");
    }

    public int countActiveTasks(User user){
        return (int) user.getTasks().stream().filter(task -> Boolean.TRUE.equals(task.getIsActive())).count();
    }

    public int countInactiveTasks(User user){
        return (int) user.getTasks().stream().filter(task -> Boolean.FALSE.equals(task.getIsActive())).count();
    }

    public int countPendingTasks(User user){
        return (int) user.getTasks().stream().filter(task -> task.getStatus() == TaskStatus.PENDING).count();
    }

    public int countInProgressTasks(User user){
        return (int) user.getTasks().stream().filter(task -> task.getStatus() == TaskStatus.IN_PROGRESS).count();
    }

    public int countCompletedTasks(User user){
        return (int) user.getTasks().stream().filter(task -> task.getStatus() == TaskStatus.COMPLETED).count();
    }

    public int countOverdueTasks(User user){
        return (int) user.getTasks().stream().filter(task -> task.getStatus() == TaskStatus.OVERDUE).count();
    }

    public int countCancelledTasks(User user){
        return (int) user.getTasks().stream().filter(task -> task.getStatus() == TaskStatus.CANCELLED).count();
    }
}
