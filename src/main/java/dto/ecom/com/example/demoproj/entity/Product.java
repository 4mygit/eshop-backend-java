package dto.ecom.com.example.demoproj.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
     public Product(int productid, String productname, int categoryid, String image, float price) {
        this.productid = productid;
        this.productname = productname;
        this.categoryid = categoryid;
        this.image = image;
        this.price = price;
    }

    public Product() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "productid")
    private int productid;

    @Column(name = "productname")
    private String productname;

    @Column(name = "categoryid")
    private int categoryid;

    @Column(name = "price")
    private float price;

    @Column(name = "image")
    private String image;


    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public int getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(int categoryid) {
        this.categoryid = categoryid;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
