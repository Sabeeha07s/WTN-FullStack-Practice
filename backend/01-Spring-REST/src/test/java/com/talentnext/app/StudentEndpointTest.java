package com.talentnext.app;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(StudentController.class)
class StudentEndpointTest {
 @Autowired MockMvc mvc;
 @Test void fullCrud() throws Exception {
  String student="{\"studentName\":\"Demo\",\"department\":\"CSE\",\"email\":\"demo@example.com\",\"marks\":80}";
  mvc.perform(post("/students").contentType("application/json").content(student)).andExpect(status().isCreated()).andExpect(jsonPath("$.studentId").value(1));
  mvc.perform(get("/students/1")).andExpect(status().isOk());
  mvc.perform(put("/students/1").contentType("application/json").content(student.replace("80","90"))).andExpect(jsonPath("$.marks").value(90));
  mvc.perform(delete("/students/1")).andExpect(status().isNoContent());
  mvc.perform(get("/students/1")).andExpect(status().isNotFound());
 }
}
