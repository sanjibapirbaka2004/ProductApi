package Product.PRODUCTAPI.MODEL;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "app_product")
public class Product {
    @Id

    private Long id;
    private String product;
    private double price;
}
