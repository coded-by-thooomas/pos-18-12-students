package at.thomasfroech.students.students;


import at.thomasfroech.students.common.PostalAddress;
import at.thomasfroech.students.common.StudentRef;

import java.time.LocalDate;
import java.util.List;

public record Student(
        StudentId id,
        StudentRef ref,
        StudentFirstName firstName,
        StudentLastName lastName,
        StudentEmail email,
        CompanyName company,
        StudentPhone phone,
        PostalAddress homeAddress,
        PostalAddress correspondenceAddress,
        LocalDate registeredOn,
        StudentStatusEnum status,
        boolean active,
        List<StudentNote> notes) {
}

