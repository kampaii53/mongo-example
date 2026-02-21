package ru.kampaii.domain;

import lombok.Builder;
import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "documents")
@Builder
public class PersonDocument {

    @Id
    private ObjectId id;
    private String personId;
    private String number;
    private String series;
}