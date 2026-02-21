package ru.kampaii.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.kampaii.domain.Person;
import ru.kampaii.domain.PersonDocument;

import java.util.List;
import java.util.UUID;

@Repository
public interface PersonDocumentRepository extends MongoRepository<PersonDocument, UUID> {

    List<PersonDocument> findAllByPersonId(String personID);
}
