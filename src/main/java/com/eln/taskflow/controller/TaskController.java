// Made by ELN
package com.eln.taskflow.controller;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.dto.Dtos.*;
import com.eln.taskflow.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/tasks") public class TaskController {
    private final TaskService service; public TaskController(TaskService s){service=s;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public TaskResponse create(@Valid @RequestBody TaskRequest r){return service.create(r);}
    @GetMapping public PageResponse<TaskResponse> search(@RequestParam(required=false) TaskStatus status,
        @RequestParam(required=false) TaskPriority priority,@RequestParam(required=false) Long projectId,
        @RequestParam(required=false) Long assigneeId,@RequestParam(required=false) String q,
        @RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){
        return service.search(status,priority,projectId,assigneeId,q,page,size); }
    @GetMapping("/stats") public StatsResponse stats(){return service.stats();}
    @GetMapping("/{id}") public TaskResponse get(@PathVariable Long id){return service.get(id);}
    @PutMapping("/{id}") public TaskResponse update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){return service.update(id,r);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
