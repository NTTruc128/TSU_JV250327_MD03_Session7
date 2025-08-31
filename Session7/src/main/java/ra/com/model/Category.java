package ra.com.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Table(name="Category")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Category {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column (name = "category_id")
    private Long cateId;

    @Column (name = "category_name", unique = true, nullable = false)
    private String cateName;

    @Column (name = "description", nullable = false)
    private String description;

    @Column (name = "status", columnDefinition = "bit", nullable = false)
    private Boolean status;

}
