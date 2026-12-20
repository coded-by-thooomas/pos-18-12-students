package at.thomasfroech.students.students.dto;

import at.thomasfroech.students.students.Student;

import java.time.LocalDate;

public record StudentResponse(
        String id,
        String ref,
        String firstName,
        String lastName,
        String email,
        String company,
        String phone,
        LocalDate registeredOn,
        String status,
        boolean active
) {
    public static StudentResponse from(Student s) {
        return new StudentResponse(
                String.valueOf(s.id().value()),
                s.ref().value(),
                s.firstName().value(),
                s.lastName().value(),
                s.email().value(),
                s.company() == null ? null : s.company().value(),
                s.phone() == null ? null : s.phone().value(),
                s.registeredOn(),
                s.status().name(),
                s.active());
    }
}
