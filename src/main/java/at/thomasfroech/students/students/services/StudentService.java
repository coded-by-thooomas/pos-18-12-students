package at.thomasfroech.students.students.services;

import at.thomasfroech.students.common.StudentRef;
import at.thomasfroech.students.students.Student;
import at.thomasfroech.students.students.StudentPort;
import at.thomasfroech.students.students.commands.CreateStudentCommand;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService implements StudentPort {
    @Override
    public List<Student> findAll() {
        return List.of();
    }

    @Override
    public Optional<Student> findByRef(StudentRef ref) {
        return Optional.empty();
    }

    @Override
    public Student create(CreateStudentCommand cmd) {
        return null;
    }
}
