package ra.com.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Table (name="Product")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="product_id")
    private Long productId;
    @Column (name="product_name", unique = true, nullable = false)
    private String productName;
    @Column (name="description", nullable = false)
    private String description;
    @Column (name="price", nullable = false, columnDefinition = "double check(price > 0)")
    private double price;

    private Long categoryId;
}
