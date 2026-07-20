package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

import java.util.ArrayList;

public class DrugRepositoryImpl implements DrugRepository{
    private ArrayList<Drug> drugs = new ArrayList<Drug>();
    private int count;

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public void save(Drug drug){
        if(newDrug(drug)){
            saveDrug(drug);
        }else{
            Drug foundDrug = findById(drug.getId());
            drugs.remove(foundDrug);
            drugs.add(drug);
        }

    }

    private void saveDrug(Drug drug) {
        drug.setId(++count);
        drugs.add(drug);
    }

    private boolean newDrug(Drug drug) {
        if(drug.getId() == 0){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void delete(Drug drug){
        drugs.remove(drug);
    }

    @Override
    public Drug findById(int id){
        for(Drug drug : drugs){
            if(drug.getId() == id){
                return drug;
            }
        }
        return null;
    }

    @Override
    public void deleteAll(){
        drugs.removeAll(drugs);
    }

}
