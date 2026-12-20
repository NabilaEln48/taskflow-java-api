// Made by ELN
package com.eln.taskflow;
import com.eln.taskflow.domain.*;
import com.eln.taskflow.dto.Dtos.*;
import com.eln.taskflow.repository.TaskRepository;
import com.eln.taskflow.service.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock TaskRepository repo; @Mock ProjectService projects; @Mock UserService users; @Mock LabelService labels;
    @InjectMocks TaskService service;
    @Test void createAppliesStatusPriorityAndAssignee(){
        User owner=new User("Nabila","n@example.com");
        Project project=new Project("API","desc",owner);
        when(projects.find(1L)).thenReturn(project);
        when(users.find(2L)).thenReturn(owner);
        when(repo.save(any(Task.class))).thenAnswer(i->i.getArgument(0));
        var res=service.create(new TaskRequest("Ship it","desc",TaskStatus.IN_PROGRESS,TaskPriority.HIGH,null,1L,2L,null));
        assertEquals(TaskStatus.IN_PROGRESS,res.status());
        assertEquals(TaskPriority.HIGH,res.priority());
        assertFalse(res.overdue());
    }
    @Test void overdueWhenPastDueAndNotDone(){
        Task t=new Task("Late","desc",new Project("P","d",new User("A","a@example.com")));
        t.setDueDate(java.time.LocalDate.now().minusDays(2));
        assertTrue(t.isOverdue());
        t.setStatus(TaskStatus.DONE);
        assertFalse(t.isOverdue());
    }
}
