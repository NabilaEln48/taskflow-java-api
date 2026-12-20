// Made by ELN
package com.eln.taskflow.config;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
@Component
public class SeedData implements CommandLineRunner {
    private final UserRepository users; private final ProjectRepository projects;
    private final TaskRepository tasks; private final LabelRepository labels; private final CommentRepository comments;
    public SeedData(UserRepository u,ProjectRepository p,TaskRepository t,LabelRepository l,CommentRepository c){
        users=u;projects=p;tasks=t;labels=l;comments=c; }
    @Override public void run(String... args){
        if(users.count()>0) return;
        User nabila=users.save(new User("Nabila","nabila@example.com"));
        User sam=users.save(new User("Sam","sam@example.com"));
        Project api=projects.save(new Project("TaskFlow API","Backend for task tracking",nabila));
        Project site=projects.save(new Project("Portfolio Site","Personal portfolio refresh",nabila));
        Label bug=labels.save(new Label("bug","#c0392b"));
        Label feature=labels.save(new Label("feature","#2980b9"));
        Task t1=new Task("Design task endpoints","CRUD plus filtering and pagination",api);
        t1.setStatus(TaskStatus.DONE); t1.setPriority(TaskPriority.HIGH); t1.setAssignee(nabila); t1.getLabels().add(feature);
        Task t2=new Task("Fix overdue flag","Tasks past due date should report overdue",api);
        t2.setStatus(TaskStatus.IN_PROGRESS); t2.setPriority(TaskPriority.URGENT);
        t2.setDueDate(LocalDate.now().minusDays(1)); t2.setAssignee(sam); t2.getLabels().add(bug);
        Task t3=new Task("Write README examples","Curl examples for every endpoint",site);
        t3.setDueDate(LocalDate.now().plusDays(3)); t3.setAssignee(nabila);
        tasks.saveAll(java.util.List.of(t1,t2,t3));
        comments.save(new Comment("Started on the overdue check.",t2,sam));
    }
}
