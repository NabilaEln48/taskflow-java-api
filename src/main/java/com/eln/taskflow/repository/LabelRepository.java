// Made by ELN
package com.eln.taskflow.repository;
import com.eln.taskflow.domain.Label;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LabelRepository extends JpaRepository<Label,Long> {
    java.util.Optional<Label> findByNameIgnoreCase(String name);
}
