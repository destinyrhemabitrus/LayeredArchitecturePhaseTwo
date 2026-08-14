package ng.ourChemo.dtos.responses;

public class AddDrugResponse {
    private int id;
    private int quantity;
    private String drugName;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    @Override
    public String toString() {
        return "AddDrugResponse{" +
                "id=" + id +
                ", quantity=" + quantity +
                ", drugName='" + drugName + '\'' +
                '}';
    }
}
