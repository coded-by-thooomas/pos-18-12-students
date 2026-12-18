package at.thomasfroech.students.students;

import at.thomasfroech.students.students.richtypes.StudentNoteId;

import java.time.LocalDateTime;

public record StudentNote(
        StudentNoteId id,
        StudentNoteKindEnum kind,
        NoteText text,
        LocalDateTime recordedAt
) {
}
