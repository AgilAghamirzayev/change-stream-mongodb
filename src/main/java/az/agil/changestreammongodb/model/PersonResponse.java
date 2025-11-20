package az.agil.changestreammongodb.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor(staticName = "of")
public class PersonResponse {
    private String name;
    private Integer age;
}
