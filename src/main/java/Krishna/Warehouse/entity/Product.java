package Krishna.Warehouse.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    private int id;
    private String name;
    private String description;
    private String vendor;
    private int price;
    private int stock;
    private String currency;
    private String image_url;
    private String sku;

}
