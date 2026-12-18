package at.thomasfroech.students.common;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PostalAddress {

    @NotNull
    @Column(length = 120)
    private StreetName streetName;

    @NotNull
    @Column(length = 16)
    private HouseNumber houseNumber;

    @NotNull
    @Column(length = 10)
    private PostalCode postalCode;

    @NotNull
    @Column(length = 120)
    private CityName city;

    @NotNull
    @Column(length = 2)
    private CountryCode countryCode;
}
