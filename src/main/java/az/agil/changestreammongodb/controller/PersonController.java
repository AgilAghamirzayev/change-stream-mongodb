package az.agil.changestreammongodb.controller;

import az.agil.changestreammongodb.model.PersonRequest;
import az.agil.changestreammongodb.model.PersonResponse;
import az.agil.changestreammongodb.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService personService;

    @PostMapping
    public Mono<PersonResponse> createPerson(@RequestBody PersonRequest personRequest) {
        return personService.save(personRequest);
    }

    @PutMapping("/{id}")
    public Mono<PersonResponse> updatePerson(@PathVariable String id, @RequestBody PersonRequest personRequest) {
        return personService.findById(id, personRequest);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deletePerson(@PathVariable String id) {
        return personService.deleteById(id);
    }

}
