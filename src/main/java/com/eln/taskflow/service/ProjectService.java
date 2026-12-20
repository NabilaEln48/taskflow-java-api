// Made by ELN
package com.eln.taskflow.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.eln.taskflow.domain.Project; import com.eln.taskflow.dto.Dtos.*; import com.eln.taskflow.exception.NotFoundException; import com.eln.taskflow.repository.ProjectRepository;
@Service public class ProjectService {
    private final ProjectRepository repo; private final UserService users;
    public ProjectService(ProjectRepository r,UserService u){repo=r;users=u;}
    public ProjectResponse create(ProjectRequest req){return ProjectResponse.from(repo.save(new Project(req.name(),req.description(),users.find(req.ownerId()))));}
    public List<ProjectResponse> list(Long ownerId){ var all = ownerId==null? repo.findAll() : repo.findByOwnerId(ownerId);
        return all.stream().map(ProjectResponse::from).toList(); }
    public ProjectResponse get(Long id){return ProjectResponse.from(find(id));}
    public Project find(Long id){return repo.findById(id).orElseThrow(()->new NotFoundException("Project not found: "+id));}
    public void delete(Long id){repo.delete(find(id));}
}
