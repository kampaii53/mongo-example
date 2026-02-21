package ru.kampaii.domain;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "persons")
@Builder
public class Person {

    @Id
    private String id;
    private String firstname;
    private String lastname;
}