package ru.kampaii.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.kampaii.model.PersonDocumentDto;
import ru.kampaii.model.PersonDto;
import ru.kampaii.service.PersonService;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final PersonService personService;

    @GetMapping("/person/{id}")
    public PersonDto getPerson(@PathVariable String id) {
        return personService.findById(id);
    }

    @PostMapping("/person")
    public PersonDto createPerson(@RequestBody PersonDto person) {
        return personService.create(person);
    }

    @PostMapping("/person/{id}/documents")
    private PersonDocumentDto addDocument(@PathVariable String id,@RequestBody PersonDocumentDto documentDto) {
        return personService.addDocument(id, documentDto);
    }
}
