package ru.kampaii.model;

import java.util.List;

public record PersonDto(String id, String firstname, String lastname, List<PersonDocumentDto> documents) {
}
