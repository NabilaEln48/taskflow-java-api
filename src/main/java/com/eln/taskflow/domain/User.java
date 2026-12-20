// Made by ELN
package com.eln.taskflow.domain;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="users")
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false, unique=true) private String email;
    protected User() {}
    public User(String name,String email){this.name=name;this.email=email;}
    public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
    public void setName(String n){name=n;} public void setEmail(String e){email=e;}
}
