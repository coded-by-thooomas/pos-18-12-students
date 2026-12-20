package at.thomasfroech.students.common;

public record PostalAddress(StreetName streetName, HouseNumber houseNumber, PostalCode postalCode, CityName city,CountryCode countryCode) {
}
