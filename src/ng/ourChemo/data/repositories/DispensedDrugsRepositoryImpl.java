package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrugs;

import java.util.ArrayList;

public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {

    private ArrayList<DispensedDrugs> drugs = new ArrayList<DispensedDrugs>();
    private int count;

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public void save(DispensedDrugs drug){
        if(newDispensedDrugs(drug)){
            saveDispensedDrugs(drug);
        }else{
            DispensedDrugs foundDispensedDrugs = findById(drug.getId());
            drugs.remove(foundDispensedDrugs);
            drugs.add(drug);
        }

    }

    private void saveDispensedDrugs(DispensedDrugs drug) {
        drug.setId(++count);
        drugs.add(drug);
    }

    private boolean newDispensedDrugs(DispensedDrugs drugs) {
        if(drugs.getId() == 0){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void delete(DispensedDrugs drug){
        drugs.remove(drug);
    }

    @Override
    public DispensedDrugs findById(int id){
        for(DispensedDrugs drug : drugs){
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
