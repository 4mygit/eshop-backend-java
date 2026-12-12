package dto.ecom.com.example.demoproj.dto;

public class CategoryCustomOutBoundDTO {

    private int id;
    private String category;
    private String type;
    private int calcualtedValueNotInDBTable;

    public CategoryCustomOutBoundDTO(int id, String category, String type, int calcualtedValueNotInDBTable) {
        this.id = id;
        this.category = category;
        this.type = type;
       // this.calcualtedValueNotInDBTable = calcualtedValueNotInDBTable;
    }

    public int getId() {
        return id;
    }

    public int getCalcualtedValueNotInDBTable() {
        return calcualtedValueNotInDBTable;
    }

    public void setCalcualtedValueNotInDBTable(int calcualtedValueNotInDBTable) { this.calcualtedValueNotInDBTable = calcualtedValueNotInDBTable; }

    public void setId(int id) {
        this.id = id;
    }

    public CategoryCustomOutBoundDTO() {
    }

    public CategoryCustomOutBoundDTO(String category) {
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