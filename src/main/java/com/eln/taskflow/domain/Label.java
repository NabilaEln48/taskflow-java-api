// Made by ELN
package com.eln.taskflow.domain;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="labels")
public class Label {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true) private String name;
    private String color;
    protected Label() {}
    public Label(String name,String color){this.name=name;this.color=color;}
    public Long getId(){return id;} public String getName(){return name;} public String getColor(){return color;}
    public void setName(String n){name=n;} public void setColor(String c){color=c;}
}
