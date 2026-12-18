package at.thomasfroech.students.common.converters;

import at.thomasfroech.students.common.StudentRef;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class StudentRefConverter extends AbstractSingleValueConverter<StudentRef, String> {
    public StudentRefConverter() {
        super(StudentRef::new);
    }
}
