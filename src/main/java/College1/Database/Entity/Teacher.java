package College1.Database.Entity;

//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Bean;
//import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Component;

import java.beans.JavaBean;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
//@Table("Teacher")
//@Entity
@JavaBean
public class Teacher {

    @Id
    private int id;
    private String name;
    private String address;
    private String position1;
}
