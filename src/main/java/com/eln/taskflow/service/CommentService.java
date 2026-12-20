// Made by ELN
package com.eln.taskflow.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.eln.taskflow.domain.Comment; import com.eln.taskflow.dto.Dtos.*; import com.eln.taskflow.repository.CommentRepository;
@Service public class CommentService {
    private final CommentRepository repo; private final TaskService tasks; private final UserService users;
    public CommentService(CommentRepository r,TaskService t,UserService u){repo=r;tasks=t;users=u;}
    public CommentResponse add(Long taskId,CommentRequest req){
        return CommentResponse.from(repo.save(new Comment(req.body(),tasks.find(taskId),users.find(req.authorId())))); }
    public List<CommentResponse> list(Long taskId){ tasks.find(taskId);
        return repo.findByTaskIdOrderByCreatedAtAsc(taskId).stream().map(CommentResponse::from).toList(); }
}
