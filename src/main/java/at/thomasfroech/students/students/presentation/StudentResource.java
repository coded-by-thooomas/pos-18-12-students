package at.thomasfroech.students.students.presentation;

import at.thomasfroech.students.common.StudentRef;
import at.thomasfroech.students.students.commands.CreateStudentCommand;
import at.thomasfroech.students.students.Student;
import at.thomasfroech.students.students.StudentPort;
import at.thomasfroech.students.students.dto.StudentResponse;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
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

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping("/students")
public class StudentResource {

    private final StudentPort studentPort;

    public StudentResource(StudentPort studentPort) {
        this.studentPort = studentPort;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<StudentResponse>>> list() {
        List<EntityModel<StudentResponse>> items = studentPort.findAll().stream()
                .map(this::toModel)
                .toList();
        return ResponseEntity.ok(CollectionModel.of(items,
                linkTo(methodOn(StudentResource.class).list()).withSelfRel()));
    }

    @GetMapping("/{ref}")
    public ResponseEntity<EntityModel<StudentResponse>> getByRef(@PathVariable String ref) {
        return studentPort.findByRef(new StudentRef(ref))
                .map(this::toModel)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<EntityModel<StudentResponse>> create(
            @Valid @RequestBody CreateStudentCommand command) {

        Student created = studentPort.create(command);
        EntityModel<StudentResponse> model = toModel(created);

        URI location = linkTo(methodOn(StudentResource.class)
                .getByRef(created.ref().value())).toUri();
        return ResponseEntity.created(location).body(model);
    }

    private EntityModel<StudentResponse> toModel(Student student) {
        StudentResponse dto = StudentResponse.from(student);
        return EntityModel.of(dto,
                linkTo(methodOn(StudentResource.class).getByRef(dto.ref())).withSelfRel(),
                linkTo(methodOn(StudentResource.class).list()).withRel("students"));
    }
}
