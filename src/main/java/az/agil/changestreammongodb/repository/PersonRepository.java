package az.agil.changestreammongodb.repository;

import az.agil.changestreammongodb.document.PersonDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface PersonRepository extends ReactiveMongoRepository<PersonDocument, String> {

}
