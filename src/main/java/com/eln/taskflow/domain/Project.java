// Made by ELN
package com.eln.taskflow.domain;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="projects")
public class Project {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    private String description;
    @ManyToOne(optional=false) private User owner;
    private LocalDateTime createdAt = LocalDateTime.now();
    protected Project() {}
    public Project(String name,String description,User owner){this.name=name;this.description=description;this.owner=owner;}
    public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
    public User getOwner(){return owner;} public LocalDateTime getCreatedAt(){return createdAt;}
    public void setName(String n){name=n;} public void setDescription(String d){description=d;}
}
