package ng.ourChemo.data.models;

import java.time.LocalDateTime;
import java.util.List;

public class DispensedDrugs {
    private int id;
    private List<DispensedDrug> drugs;
    private String saleDate;
    private User dispensedBy;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<DispensedDrug> getDrugs() {
        return drugs;
    }

    public void setDrugs(List<DispensedDrug> drugs) {
        this.drugs = drugs;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(String saleDate) {
        this.saleDate = saleDate;
    }

    public User getDispensedBy() {
        return dispensedBy;
    }

    public void setDispensedBy(User dispensedBy) {
        this.dispensedBy = dispensedBy;
    }
}
