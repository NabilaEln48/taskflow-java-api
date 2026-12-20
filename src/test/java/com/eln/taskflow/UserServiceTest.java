// Made by ELN
package com.eln.taskflow;
import com.eln.taskflow.dto.Dtos.UserRequest;
import com.eln.taskflow.exception.ConflictException;
import com.eln.taskflow.repository.UserRepository;
import com.eln.taskflow.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock UserRepository repo; @InjectMocks UserService service;
    @Test void duplicateEmailRejected(){
        when(repo.existsByEmail("n@example.com")).thenReturn(true);
        assertThrows(ConflictException.class,()->service.create(new UserRequest("Nabila","n@example.com")));
    }
}
