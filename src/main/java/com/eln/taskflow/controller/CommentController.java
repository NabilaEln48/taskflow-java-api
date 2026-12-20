// Made by ELN
package com.eln.taskflow.controller;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.dto.Dtos.*;
import com.eln.taskflow.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/tasks/{taskId}/comments") public class CommentController {
    private final CommentService service; public CommentController(CommentService s){service=s;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public CommentResponse add(@PathVariable Long taskId,@Valid @RequestBody CommentRequest r){return service.add(taskId,r);}
    @GetMapping public List<CommentResponse> list(@PathVariable Long taskId){return service.list(taskId);}
}
