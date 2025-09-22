package ra.md4_ss08_01.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String cateName;
    private String description;
    private boolean status;
    @OneToMany(mappedBy ="category",cascade = CascadeType.ALL)
    List<Book> books;
}
