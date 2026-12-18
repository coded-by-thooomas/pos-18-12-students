package at.thomasfroech.students.students;

import java.time.LocalDateTime;

public record StudentNote(
        StudentNoteId id,
        StudentNoteKindEnum kind,
        NoteText text,
        LocalDateTime recordedAt
) {
}
