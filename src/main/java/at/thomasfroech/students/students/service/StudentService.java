package at.thomasfroech.students.students.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import at.thomasfroech.students.common.StudentRef;
import at.thomasfroech.students.students.CreateStudentCommand;
import at.thomasfroech.students.students.Student;
import at.thomasfroech.students.students.StudentId;
import at.thomasfroech.students.students.StudentPort;
import org.springframework.stereotype.Service;

@Service
public class StudentService implements StudentPort {

    private final Map<String, Student> store = new ConcurrentHashMap<>();

    @Override
    public List<Student> findAll() {
        return List.copyOf(store.values());
    }

    @Override
    public Optional<Student> findByRef(StudentRef ref) {
        return Optional.ofNullable(store.get(ref.value()));
    }

    @Override
    public Student create(CreateStudentCommand cmd) {
        StudentId id = new StudentId(UUID.randomUUID().toString());
        StudentRef ref = new StudentRef("STU-" + UUID.randomUUID().toString().substring(0, 8));

        Student student = new Student(
                id,
                ref,
                cmd.firstName(),
                cmd.lastName(),
                cmd.email(),
                cmd.company(),
                cmd.phone(),
                cmd.homeAddress(),
                cmd.correspondenceAddress(),
                cmd.registeredOn() != null ? cmd.registeredOn() : LocalDate.now(),
                cmd.status(),
                true,
                List.of()
        );

        store.put(ref.value(), student);
        return student;
    }
}
