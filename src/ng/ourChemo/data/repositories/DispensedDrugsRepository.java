package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrugs;

public interface DispensedDrugsRepository {
    long count();

    void save(DispensedDrugs drugs);

    void delete(DispensedDrugs drugs);

    void deleteAll();

    DispensedDrugs findById(int id);

}
