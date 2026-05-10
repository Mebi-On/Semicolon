import java.math.BigDecimal;

public class Product {
    private String id;
    private String name;
    private BigDecimal price;
    private String description;
    private ProductCategory category;

    public Product(String id, String name,String description, ProductCategory category){
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
    }
}
