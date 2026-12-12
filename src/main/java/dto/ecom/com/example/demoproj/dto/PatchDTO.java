package dto.ecom.com.example.demoproj.dto;


public class PatchDTO {
    //private int id;
    private String category;
    private String type;

    public PatchDTO() {
    }

    //public PatchDTO(int id, String category, String type) {
    public PatchDTO( String category, String type) {
       // this.id = id;
        this.category = category;
        this.type = type;
    }
/*
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

*/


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