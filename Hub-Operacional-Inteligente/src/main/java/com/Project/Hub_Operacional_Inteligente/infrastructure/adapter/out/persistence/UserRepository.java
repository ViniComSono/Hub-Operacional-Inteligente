package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence;

import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    User findByUserNameIgnoreCase(String userName);
    List<User> findByUserNameContainingIgnoreCase(String userName);

    User findByEmailIgnoreCase(String email);
    List<User> findByEmailContainingIgnoreCase(String email);

    User findByCellPhoneIgnoreCase(String cellPhone);
    List<User> findByCellPhoneContainingIgnoreCase(String cellPhone);

    List<User> findByIsActive(Boolean isActive);

    List<User> findByCreatedAt(LocalDate createdAt);
    List<User> findByUpdatedAt(LocalDate updatedAt);

    Boolean existsByUserName(String userName);
    Boolean existsByEmail(String email);
    Boolean existsByCellPhone(String name);
}
