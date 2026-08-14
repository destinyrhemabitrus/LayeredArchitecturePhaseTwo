package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Batch;

import java.time.LocalDate;
import java.util.ArrayList;

public class BatchRepositoryImpl implements BatchRepository{
    private static ArrayList<Batch> batches = new ArrayList<Batch>();
    private static int count;

    @Override
    public int count() {
        return batches.size();
    }

    @Override
    public void save(Batch batch){
        if(newBatch(batch)){
            saveBatch(batch);
        }else{
            Batch foundBatch = findById(batch.getId());
            batches.remove(foundBatch);
            batches.add(batch);
        }

    }

    private void saveBatch(Batch batch) {
        batch.setId(++count);
        batches.add(batch);
    }

    private boolean newBatch(Batch batch) {
        if(batch.getId() == 0){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void delete(Batch batch){
        batches.remove(batch);
    }

    @Override
    public Batch findById(int id){
        for(Batch batch : batches){
            if(batch.getId() == id){
                return batch;
            }
        }
        return null;
    }

    @Override
    public void deleteAll(){
        batches.removeAll(batches);
        count = 0;
    }

    @Override
    public void deleteById(int id){
        for(Batch batch : batches){
            if(batch.getId() == id){
                batches.remove(id);
            }
        }
    }

    @Override
    public Batch findBatchByDrugIdAndExpiryDate(int drugId, LocalDate expiryDate){
        for(Batch batch : batches){
            if(batch.getDrugId() == drugId && batch.getExpiryDate().isEqual(expiryDate)){
                return batch;
            }
        }
        return null;
    }


}
