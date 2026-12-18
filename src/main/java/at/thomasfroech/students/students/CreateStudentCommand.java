package at.thomasfroech.students.students;

import at.thomasfroech.students.common.PostalAddress;
import at.thomasfroech.students.students.commands.StudentNoteCommand;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public record CreateStudentCommand(
        @NotNull @Valid StudentFirstName firstName,
        @NotNull @Valid StudentLastName lastName,
        @NotNull @Valid StudentEmail email,
        @Valid CompanyName company,
        @Valid StudentPhone phone,
        @NotNull @Valid PostalAddress homeAddress,
        @Valid PostalAddress correspondenceAddress,
        LocalDate registeredOn,
        @NotNull StudentStatusEnum status,
        List<StudentNoteCommand> notes
) {}
