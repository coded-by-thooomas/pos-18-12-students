package at.thomasfroech.students.students;

import at.thomasfroech.students.common.StudentRef;
import at.thomasfroech.students.students.commands.CreateStudentCommand;

import java.util.List;
import java.util.Optional;

public interface StudentPort {
    List<Student> findAll();
    Optional<Student> findByRef(StudentRef ref);
    Student create(CreateStudentCommand cmd);
}
