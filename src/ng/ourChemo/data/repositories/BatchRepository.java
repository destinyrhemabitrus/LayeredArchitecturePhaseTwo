package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Batch;

import java.time.LocalDate;

public interface BatchRepository {
    int count();

    void save(Batch batch);

    void delete(Batch batch);

    void deleteAll();

    Batch findById(int id);

    void deleteById(int id);

    Batch findBatchByDrugIdAndExpiryDate(int drugId, LocalDate expiryDate);

}
