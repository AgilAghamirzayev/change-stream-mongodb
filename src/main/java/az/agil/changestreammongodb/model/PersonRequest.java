package az.agil.changestreammongodb.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor(staticName = "of")
public class PersonRequest {
    private String name;
    private Integer age;
}
