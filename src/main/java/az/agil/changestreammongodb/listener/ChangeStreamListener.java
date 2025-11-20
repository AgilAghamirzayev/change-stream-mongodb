package az.agil.changestreammongodb.listener;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.match;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.newAggregation;

import az.agil.changestreammongodb.document.PersonDocument;
import com.mongodb.client.model.changestream.FullDocument;
import com.mongodb.client.model.changestream.OperationType;
import jakarta.annotation.PostConstruct;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ChangeStreamEvent;
import org.springframework.data.mongodb.core.ChangeStreamOptions;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class ChangeStreamListener {

    public static final List<String> SUPPORTED_OPERATIONS = List.of("update", "replace", "insert", "delete");
    public static final String OPERATION_TYPE_KEY = "operationType";
    public static final String PERSONS_COLLECTION = "persons";

    private final ReactiveMongoTemplate reactiveMongoTemplate;

    @PostConstruct
    public void setupChangeStream() {
        log.info("setupChangeStream().START");

        ChangeStreamOptions options = ChangeStreamOptions.builder()
                .filter(newAggregation(
                        match(Criteria.where(OPERATION_TYPE_KEY).in(SUPPORTED_OPERATIONS))))
                .fullDocumentLookup(FullDocument.UPDATE_LOOKUP)
                .build();

        reactiveMongoTemplate.changeStream(PERSONS_COLLECTION, options, PersonDocument.class)
                .doOnNext(this::processChangeStreamEvent)
                .doOnError(error -> log.error("setupChangeStream().ERROR", error))
                .subscribe();

        log.info("setupChangeStream().RUNNING");
    }

    private void processChangeStreamEvent(ChangeStreamEvent<PersonDocument> event) {
        OperationType operationType = event.getOperationType();
        String collection = event.getCollectionName();
        PersonDocument body = event.getBody();
        PersonDocument bodyBeforeChange = event.getBodyBeforeChange();

        log.info("REAL-TIME CHANGE DETECTED on collection '{}'", collection);
        log.info("  Operation Type: {}", operationType);

        switch (operationType) {
            case INSERT -> log.info("   New Person Created: {}", body);
            case UPDATE, REPLACE -> log.info("   Person Updated: {}", body);
            case DELETE -> log.warn("   Person Deleted: {}", bodyBeforeChange);
            case null -> log.warn("   Operation Type is null");
            default -> log.debug("   Other operation type detected: {}", operationType);
        }

    }
}
