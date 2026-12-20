// Made by ELN
package com.eln.taskflow.controller;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.dto.Dtos.*;
import com.eln.taskflow.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/labels") public class LabelController {
    private final LabelService service; public LabelController(LabelService s){service=s;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public LabelResponse create(@Valid @RequestBody LabelRequest r){return service.create(r);}
    @GetMapping public List<LabelResponse> list(){return service.list();}
}
