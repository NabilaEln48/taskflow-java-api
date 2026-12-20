// Made by ELN
package com.eln.taskflow.dto;
import com.eln.taskflow.domain.*;
import jakarta.validation.constraints.*;
import java.time.*;
import java.util.*;
public final class Dtos {
    private Dtos() {}
    public record UserRequest(@NotBlank String name, @NotBlank @Email String email) {}
    public record UserResponse(Long id, String name, String email) {
        public static UserResponse from(User u){return new UserResponse(u.getId(),u.getName(),u.getEmail());} }
    public record ProjectRequest(@NotBlank String name, String description, @NotNull Long ownerId) {}
    public record ProjectResponse(Long id, String name, String description, Long ownerId, LocalDateTime createdAt) {
        public static ProjectResponse from(Project p){return new ProjectResponse(p.getId(),p.getName(),p.getDescription(),p.getOwner().getId(),p.getCreatedAt());} }
    public record LabelRequest(@NotBlank String name, String color) {}
    public record LabelResponse(Long id, String name, String color) {
        public static LabelResponse from(Label l){return new LabelResponse(l.getId(),l.getName(),l.getColor());} }
    public record TaskRequest(@NotBlank String title, String description, TaskStatus status, TaskPriority priority,
                              LocalDate dueDate, @NotNull Long projectId, Long assigneeId, Set<Long> labelIds) {}
    public record TaskResponse(Long id, String title, String description, TaskStatus status, TaskPriority priority,
                               LocalDate dueDate, boolean overdue, Long projectId, Long assigneeId, List<String> labels,
                               LocalDateTime createdAt, LocalDateTime updatedAt) {
        public static TaskResponse from(Task t){return new TaskResponse(t.getId(),t.getTitle(),t.getDescription(),t.getStatus(),t.getPriority(),
            t.getDueDate(),t.isOverdue(),t.getProject().getId(),t.getAssignee()==null?null:t.getAssignee().getId(),
            t.getLabels().stream().map(Label::getName).sorted().toList(),t.getCreatedAt(),t.getUpdatedAt());} }
    public record CommentRequest(@NotBlank String body, @NotNull Long authorId) {}
    public record CommentResponse(Long id, String body, Long taskId, Long authorId, LocalDateTime createdAt) {
        public static CommentResponse from(Comment c){return new CommentResponse(c.getId(),c.getBody(),c.getTask().getId(),c.getAuthor().getId(),c.getCreatedAt());} }
    public record PageResponse<T>(List<T> content, int page, int size, long totalElements, int totalPages) {}
    public record StatsResponse(long total, long todo, long inProgress, long inReview, long done, long overdue) {}
}
