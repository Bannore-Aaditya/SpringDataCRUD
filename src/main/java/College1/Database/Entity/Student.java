package College1.Database.Entity;

//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
//@Entity
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Student")
public class Student {
    @Id
    private String rollno;
    private String name;
    private Long contactno ;
    private String address ;

}
