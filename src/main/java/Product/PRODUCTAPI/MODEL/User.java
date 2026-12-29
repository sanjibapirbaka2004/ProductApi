package Product.PRODUCTAPI.MODEL;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "app_user")
public class User {
    @Id

    private Long id;
    private String username;
    private String password;
    private String role;

}
