package dto.ecom.com.example.demoproj;

public class CategoryUpdateDTO {
    private int id;
    private String category;
    private String type;

    public CategoryUpdateDTO(String category, String type) {
        this.category = category;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public String getType() {
        return type;
    }

}
