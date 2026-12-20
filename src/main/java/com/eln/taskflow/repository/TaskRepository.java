// Made by ELN
package com.eln.taskflow.repository;
import com.eln.taskflow.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TaskRepository extends JpaRepository<Task,Long> {
    @org.springframework.data.jpa.repository.Query("select t from Task t where (:status is null or t.status=:status) and (:priority is null or t.priority=:priority) and (:projectId is null or t.project.id=:projectId) and (:assigneeId is null or t.assignee.id=:assigneeId) and (:q is null or lower(t.title) like lower(concat('%',:q,'%')) or lower(t.description) like lower(concat('%',:q,'%')))")
    org.springframework.data.domain.Page<Task> search(@org.springframework.data.repository.query.Param("status") TaskStatus status,@org.springframework.data.repository.query.Param("priority") TaskPriority priority,@org.springframework.data.repository.query.Param("projectId") Long projectId,@org.springframework.data.repository.query.Param("assigneeId") Long assigneeId,@org.springframework.data.repository.query.Param("q") String q, org.springframework.data.domain.Pageable pageable);
    long countByStatus(TaskStatus status);
    java.util.List<Task> findByDueDateBeforeAndStatusNot(java.time.LocalDate date, TaskStatus status);
}
