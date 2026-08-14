package ng.ourChemo.data.models;

public class DispensedDrug {
    private int id;
    private Drug drug;
    private int quantity;
    private int totalPrice;

    public DispensedDrug(int quantity, Drug drug) {
        this.quantity = quantity;
        this.drug = drug;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Drug getDrug() {
        return drug;
    }

    public void setDrug(Drug drug) {
        this.drug = drug;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return quantity * drug.getPrice();
    }

}
