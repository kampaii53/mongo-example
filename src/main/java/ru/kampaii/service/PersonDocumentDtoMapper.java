package ru.kampaii.service;

import org.springframework.stereotype.Component;
import ru.kampaii.domain.PersonDocument;
import ru.kampaii.model.PersonDocumentDto;

@Component
public class PersonDocumentDtoMapper {

    public PersonDocumentDto toDto(PersonDocument document) {
        return new PersonDocumentDto(document.getId().toString(), document.getSeries(), document.getNumber());
    }
}
