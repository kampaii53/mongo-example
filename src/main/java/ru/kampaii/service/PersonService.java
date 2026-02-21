package ru.kampaii.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.kampaii.domain.Person;
import ru.kampaii.domain.PersonDocument;
import ru.kampaii.model.PersonDocumentDto;
import ru.kampaii.model.PersonDto;
import ru.kampaii.repository.PersonDocumentRepository;
import ru.kampaii.repository.PersonRepository;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;
    private final PersonDocumentRepository personDocumentRepository;
    private final PersonDtoMapper personDtoMapper;
    private final PersonDocumentDtoMapper personDocumentDtoMapper;

    public PersonDto findById(String id) {
        var person = personRepository.findById(id).orElseThrow();
        var documents = personDocumentRepository.findAllByPersonId(id).stream().map(personDocumentDtoMapper::toDto).toList();

        return personDtoMapper.toDto(person, documents);
    }

    public PersonDto create(PersonDto request) {
        return personDtoMapper.toDto(
                personRepository.save(Person.builder().firstname(request.firstname()).lastname(request.lastname()).build())
                , null
        );
    }

    public PersonDocumentDto addDocument(String id, PersonDocumentDto documentDto) {
        var person = personRepository.findById(id).orElseThrow();
        var document = personDocumentRepository.save(
                PersonDocument.builder().personId(id).number(documentDto.number()).series(documentDto.series()).build()
        );
        return personDocumentDtoMapper.toDto(document);
    }
}
