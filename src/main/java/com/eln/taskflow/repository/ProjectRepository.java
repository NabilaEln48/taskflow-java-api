// Made by ELN
package com.eln.taskflow.repository;
import com.eln.taskflow.domain.Project;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProjectRepository extends JpaRepository<Project,Long> {
    java.util.List<Project> findByOwnerId(Long ownerId);
}
