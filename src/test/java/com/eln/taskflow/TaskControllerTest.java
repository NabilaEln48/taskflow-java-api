// Made by ELN
package com.eln.taskflow;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class TaskControllerTest {
    @Autowired MockMvc mvc;
    @Test void seededTasksAreSearchable() throws Exception {
        mvc.perform(get("/api/tasks").param("q","overdue"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.totalElements").value(1))
           .andExpect(jsonPath("$.content[0].overdue").value(true));
    }
    @Test void filterByStatusAndStats() throws Exception {
        mvc.perform(get("/api/tasks").param("status","DONE"))
           .andExpect(status().isOk()).andExpect(jsonPath("$.totalElements").value(1));
        mvc.perform(get("/api/tasks/stats")).andExpect(status().isOk())
           .andExpect(jsonPath("$.total").value(3)).andExpect(jsonPath("$.overdue").value(1));
    }
    @Test void validationAndNotFound() throws Exception {
        mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"\",\"projectId\":1}"))
           .andExpect(status().isBadRequest()).andExpect(jsonPath("$.fields.title").exists());
        mvc.perform(get("/api/tasks/9999")).andExpect(status().isNotFound());
    }
    @Test void createTaskAndComment() throws Exception {
        String body=mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"New task\",\"projectId\":1,\"assigneeId\":1,\"priority\":\"LOW\"}"))
           .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long id=new com.fasterxml.jackson.databind.ObjectMapper().readTree(body).get("id").asLong();
        mvc.perform(post("/api/tasks/"+id+"/comments").contentType(MediaType.APPLICATION_JSON)
                .content("{\"body\":\"On it\",\"authorId\":1}"))
           .andExpect(status().isCreated()).andExpect(jsonPath("$.body").value("On it"));
        mvc.perform(get("/api/tasks/"+id+"/comments")).andExpect(status().isOk())
           .andExpect(jsonPath("$[0].body").value("On it"));
    }
}
