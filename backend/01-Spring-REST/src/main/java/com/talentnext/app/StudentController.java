package com.talentnext.app;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import org.springframework.web.server.ResponseStatusException; import java.util.*; import java.util.concurrent.*; import java.util.concurrent.atomic.AtomicLong;
@RestController @RequestMapping("/students") public class StudentController {
 final Map<Long,Student> students=new ConcurrentHashMap<>(); final AtomicLong ids=new AtomicLong();
 @GetMapping public Collection<Student> all(){return students.values();}
 @GetMapping("/{id}") public Student get(@PathVariable long id){Student s=students.get(id);if(s==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND);return s;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody Student s){long id=ids.incrementAndGet();Student v=new Student(id,s.studentName(),s.department(),s.email(),s.marks());students.put(id,v);return v;}
 @PutMapping("/{id}") public Student update(@PathVariable long id,@RequestBody Student s){get(id);Student v=new Student(id,s.studentName(),s.department(),s.email(),s.marks());students.put(id,v);return v;}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){get(id);students.remove(id);}
}