package ru.kampaii.service;

import org.springframework.stereotype.Component;
import ru.kampaii.domain.Person;
import ru.kampaii.model.PersonDocumentDto;
import ru.kampaii.model.PersonDto;

import java.util.List;

@Component
public class PersonDtoMapper {

    public PersonDto toDto(Person person, List<PersonDocumentDto> documents) {
        return new PersonDto(person.getId(), person.getFirstname(), person.getLastname(), documents);
    }
}
