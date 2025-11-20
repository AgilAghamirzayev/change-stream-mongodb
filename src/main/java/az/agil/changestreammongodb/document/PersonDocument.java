package az.agil.changestreammongodb.document;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("persons")
@AllArgsConstructor
public class PersonDocument {

    @Id
    private String id;
    private String name;
    private Integer age;

    public static PersonDocument of(String name, Integer age) {
        return new PersonDocument(null, name, age);
    }

}
