// Made by ELN
package com.eln.taskflow.repository;
import com.eln.taskflow.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);
}
