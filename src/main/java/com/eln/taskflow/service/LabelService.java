// Made by ELN
package com.eln.taskflow.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.eln.taskflow.domain.Label; import com.eln.taskflow.dto.Dtos.*; import com.eln.taskflow.exception.*; import com.eln.taskflow.repository.LabelRepository;
@Service public class LabelService {
    private final LabelRepository repo; public LabelService(LabelRepository r){repo=r;}
    public LabelResponse create(LabelRequest req){ if(repo.findByNameIgnoreCase(req.name()).isPresent()) throw new ConflictException("Label exists: "+req.name());
        return LabelResponse.from(repo.save(new Label(req.name(),req.color()))); }
    public List<LabelResponse> list(){return repo.findAll().stream().map(LabelResponse::from).toList();}
    public Label find(Long id){return repo.findById(id).orElseThrow(()->new NotFoundException("Label not found: "+id));}
}
