package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

public interface DrugRepository {
    long count();

    Drug save(Drug drug);

    void delete(Drug drug);

    void deleteAll();

    Drug findById(int id);

    Drug findDrugByName(String drugName);

    Drug findByBrandName(String brandName);

    Drug findDrugByNameAndBrand(String name,String brand);
}
