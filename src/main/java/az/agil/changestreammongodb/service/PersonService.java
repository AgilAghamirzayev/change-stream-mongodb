package az.agil.changestreammongodb.service;

import az.agil.changestreammongodb.document.PersonDocument;
import az.agil.changestreammongodb.model.PersonRequest;
import az.agil.changestreammongodb.model.PersonResponse;
import az.agil.changestreammongodb.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository repository;

    public Mono<PersonResponse> save(PersonRequest personRequest) {
        return repository.save(PersonDocument.of(personRequest.getName(), personRequest.getAge()))
                .map(person -> PersonResponse.of(person.getName(), person.getAge()));
    }

    public Mono<PersonResponse> findById(String id, PersonRequest personRequest) {
        return repository.findById(id)
                .flatMap(existingPersonDocument -> {
                    existingPersonDocument.setName(personRequest.getName());
                    existingPersonDocument.setAge(personRequest.getAge());
                    return repository.save(existingPersonDocument)
                            .map(person -> PersonResponse.of(person.getName(), person.getAge()));
                })
                .switchIfEmpty(Mono.error(() -> new RuntimeException("Person not found with ID: " + id)));
    }

    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

}
