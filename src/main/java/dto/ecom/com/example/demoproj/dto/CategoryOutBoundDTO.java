package dto.ecom.com.example.demoproj.dto;

public class CategoryOutBoundDTO {

    //private int id;
    private String category;
    private String type;
   // private int calcualtedValueNotInDBTable;

    public CategoryOutBoundDTO(String category, String type) {
        //this.id = id;
        this.category = category;
        this.type = type;
    }


    public CategoryOutBoundDTO() {
    }

    public CategoryOutBoundDTO(String category) {
        this.category = category;
     }

    public String getCategory() {
        return category;
    }


    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}