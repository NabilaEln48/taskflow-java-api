// Made by ELN
package com.eln.taskflow.repository;
import com.eln.taskflow.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CommentRepository extends JpaRepository<Comment,Long> {
    java.util.List<Comment> findByTaskIdOrderByCreatedAtAsc(Long taskId);
}
