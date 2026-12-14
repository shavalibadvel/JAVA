package models;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Product {

    private Integer id;
    private String title;
    private Double price;
    private String description;
    private String category;
    private String brand;

    public Product() {}

    public Product(String title, Double price) {
        this.title = title;
        this.price = price;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Product p = new Product();

        public Builder title(String title) { p.title = title; return this; }
        public Builder price(Double price) { p.price = price; return this; }
        public Builder description(String d) { p.description = d; return this; }
        public Builder category(String c) { p.category = c; return this; }
        public Builder brand(String b) { p.brand = b; return this; }
        public Product build() { return p; }
    }
}