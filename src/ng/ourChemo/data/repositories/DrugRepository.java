package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

public interface DrugRepository {
    long count();

    void save(Drug drug);

    void delete(Drug drug);

    void deleteAll();

    Drug findById(int id);

}
