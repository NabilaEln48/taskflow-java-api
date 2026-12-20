// Made by ELN
package com.eln.taskflow.controller;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.dto.Dtos.*;
import com.eln.taskflow.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/users") public class UserController {
    private final UserService service; public UserController(UserService s){service=s;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public UserResponse create(@Valid @RequestBody UserRequest r){return service.create(r);}
    @GetMapping public List<UserResponse> list(){return service.list();}
    @GetMapping("/{id}") public UserResponse get(@PathVariable Long id){return service.get(id);}
}
