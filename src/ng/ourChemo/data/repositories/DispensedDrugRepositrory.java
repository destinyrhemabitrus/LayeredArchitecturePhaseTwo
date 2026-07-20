package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;

public interface DispensedDrugRepositrory{
    long count();

    void save(DispensedDrug drug);

    void delete(DispensedDrug drug);

    void deleteAll();

    DispensedDrug findById(int id);

}
