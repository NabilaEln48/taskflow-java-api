// Made by ELN
package com.eln.taskflow.controller;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.dto.Dtos.*;
import com.eln.taskflow.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/projects") public class ProjectController {
    private final ProjectService service; public ProjectController(ProjectService s){service=s;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public ProjectResponse create(@Valid @RequestBody ProjectRequest r){return service.create(r);}
    @GetMapping public List<ProjectResponse> list(@RequestParam(required=false) Long ownerId){return service.list(ownerId);}
    @GetMapping("/{id}") public ProjectResponse get(@PathVariable Long id){return service.get(id);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
