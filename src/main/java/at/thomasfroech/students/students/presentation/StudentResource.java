package at.thomasfroech.students.students.presentation;

import at.thomasfroech.students.common.StudentRef;
import at.thomasfroech.students.students.CreateStudentCommand;
import at.thomasfroech.students.students.Student;
import at.thomasfroech.students.students.StudentPort;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/students")
public class StudentResource {

    private final StudentPort port;

    public StudentResource(StudentPort port) {
        this.port = port;
    }

    @GetMapping
    public List<Student> findAll() {
        return port.findAll();
    }

    @GetMapping("/{ref}")
    public ResponseEntity<Student> findByRef(@PathVariable String ref) {
        return port.findByRef(new StudentRef(ref))
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody CreateStudentCommand cmd) {
        Student created = port.create(cmd);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{ref}")
                .buildAndExpand(created.ref().value())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }
}
