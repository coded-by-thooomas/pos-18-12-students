package at.thomasfroech.students.students.commands;


import at.thomasfroech.students.students.NoteText;
import at.thomasfroech.students.students.StudentNoteKindEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record StudentNoteCommand(
        @NotNull StudentNoteKindEnum kind,
        @NotNull @Valid NoteText text
) {}
