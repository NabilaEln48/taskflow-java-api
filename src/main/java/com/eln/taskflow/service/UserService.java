// Made by ELN
package com.eln.taskflow.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.eln.taskflow.domain.User; import com.eln.taskflow.dto.Dtos.*; import com.eln.taskflow.exception.*; import com.eln.taskflow.repository.UserRepository;
@Service public class UserService {
    private final UserRepository repo; public UserService(UserRepository r){repo=r;}
    public UserResponse create(UserRequest req){ if(repo.existsByEmail(req.email())) throw new ConflictException("Email already registered: "+req.email());
        return UserResponse.from(repo.save(new User(req.name(),req.email()))); }
    public List<UserResponse> list(){return repo.findAll().stream().map(UserResponse::from).toList();}
    public UserResponse get(Long id){return UserResponse.from(find(id));}
    public User find(Long id){return repo.findById(id).orElseThrow(()->new NotFoundException("User not found: "+id));}
}
