// Made by ELN
package com.eln.taskflow.domain;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="tasks")
public class Task {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String title;
    private String description;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private TaskStatus status = TaskStatus.TODO;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private TaskPriority priority = TaskPriority.MEDIUM;
    private LocalDate dueDate;
    @ManyToOne(optional=false) private Project project;
    @ManyToOne private User assignee;
    @ManyToMany @JoinTable(name="task_labels", joinColumns=@JoinColumn(name="task_id"), inverseJoinColumns=@JoinColumn(name="label_id"))
    private Set<Label> labels = new HashSet<>();
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    protected Task() {}
    public Task(String title,String description,Project project){this.title=title;this.description=description;this.project=project;}
    @PreUpdate void touch(){updatedAt=LocalDateTime.now();}
    public boolean isOverdue(){return dueDate!=null && dueDate.isBefore(LocalDate.now()) && status!=TaskStatus.DONE;}
    public Long getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;}
    public TaskStatus getStatus(){return status;} public TaskPriority getPriority(){return priority;}
    public LocalDate getDueDate(){return dueDate;} public Project getProject(){return project;}
    public User getAssignee(){return assignee;} public Set<Label> getLabels(){return labels;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
    public void setTitle(String t){title=t;} public void setDescription(String d){description=d;}
    public void setStatus(TaskStatus s){status=s;} public void setPriority(TaskPriority p){priority=p;}
    public void setDueDate(LocalDate d){dueDate=d;} public void setAssignee(User u){assignee=u;}
}
