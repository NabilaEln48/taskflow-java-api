// Made by ELN
package com.eln.taskflow.domain;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="comments")
public class Comment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=2000) private String body;
    @ManyToOne(optional=false) private Task task;
    @ManyToOne(optional=false) private User author;
    private LocalDateTime createdAt = LocalDateTime.now();
    protected Comment() {}
    public Comment(String body,Task task,User author){this.body=body;this.task=task;this.author=author;}
    public Long getId(){return id;} public String getBody(){return body;} public Task getTask(){return task;}
    public User getAuthor(){return author;} public LocalDateTime getCreatedAt(){return createdAt;}
}
