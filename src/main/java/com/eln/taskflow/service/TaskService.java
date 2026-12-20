// Made by ELN
package com.eln.taskflow.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.eln.taskflow.domain.*; import com.eln.taskflow.dto.Dtos.*; import com.eln.taskflow.exception.NotFoundException; import com.eln.taskflow.repository.TaskRepository;
import org.springframework.data.domain.*;
@Service public class TaskService {
    private final TaskRepository repo; private final ProjectService projects; private final UserService users; private final LabelService labels;
    public TaskService(TaskRepository r,ProjectService p,UserService u,LabelService l){repo=r;projects=p;users=u;labels=l;}
    public TaskResponse create(TaskRequest req){ Task t=new Task(req.title(),req.description(),projects.find(req.projectId())); apply(t,req);
        return TaskResponse.from(repo.save(t)); }
    public TaskResponse update(Long id,TaskRequest req){ Task t=find(id); t.setTitle(req.title()); t.setDescription(req.description()); apply(t,req);
        return TaskResponse.from(repo.save(t)); }
    private void apply(Task t,TaskRequest req){
        if(req.status()!=null) t.setStatus(req.status());
        if(req.priority()!=null) t.setPriority(req.priority());
        t.setDueDate(req.dueDate());
        t.setAssignee(req.assigneeId()==null?null:users.find(req.assigneeId()));
        if(req.labelIds()!=null){ t.getLabels().clear(); req.labelIds().forEach(id->t.getLabels().add(labels.find(id))); }
    }
    public PageResponse<TaskResponse> search(TaskStatus status,TaskPriority priority,Long projectId,Long assigneeId,String q,int page,int size){
        Page<Task> p=repo.search(status,priority,projectId,assigneeId,(q==null||q.isBlank())?null:q,
            PageRequest.of(page,size,Sort.by(Sort.Direction.DESC,"createdAt")));
        return new PageResponse<>(p.getContent().stream().map(TaskResponse::from).toList(),p.getNumber(),p.getSize(),p.getTotalElements(),p.getTotalPages());
    }
    public TaskResponse get(Long id){return TaskResponse.from(find(id));}
    public Task find(Long id){return repo.findById(id).orElseThrow(()->new NotFoundException("Task not found: "+id));}
    public void delete(Long id){repo.delete(find(id));}
    public StatsResponse stats(){ return new StatsResponse(repo.count(),
        repo.countByStatus(TaskStatus.TODO),repo.countByStatus(TaskStatus.IN_PROGRESS),
        repo.countByStatus(TaskStatus.IN_REVIEW),repo.countByStatus(TaskStatus.DONE),
        repo.findByDueDateBeforeAndStatusNot(java.time.LocalDate.now(),TaskStatus.DONE).size()); }
}
