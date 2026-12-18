package at.thomasfroech.students.common.converters;

import at.thomasfroech.students.common.SingleValue;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.function.Function;

@Converter(autoApply = true)
public class AbstractSingleValueConverter<R extends SingleValue<B>, B> implements AttributeConverter<R,B> {

    private final Function<B, R> constructor;

    public AbstractSingleValueConverter(Function<B, R> constructor) {
        this.constructor = constructor;
    }

    @Override
    public B convertToDatabaseColumn(R attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public R convertToEntityAttribute(B dbData) {
        return dbData == null ? null : constructor.apply(dbData);
    }
}
