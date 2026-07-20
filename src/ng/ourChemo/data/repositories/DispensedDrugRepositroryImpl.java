package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;

import java.util.ArrayList;

public class DispensedDrugRepositroryImpl implements DispensedDrugRepositrory{
    private ArrayList<DispensedDrug> drugs = new ArrayList<DispensedDrug>();
    private int count;

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public void save(DispensedDrug drug){
        if(newDispensedDrugs(drug)){
            saveDispensedDrugs(drug);
        }else{
            DispensedDrug foundDispensedDrugs = findById(drug.getId());
            drugs.remove(foundDispensedDrugs);
            drugs.add(drug);
        }

    }

    private void saveDispensedDrugs(DispensedDrug drug) {
        drug.setId(++count);
        drugs.add(drug);
    }

    private boolean newDispensedDrugs(DispensedDrug drugs) {
        if(drugs.getId() == 0){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void delete(DispensedDrug drug){
        drugs.remove(drug);
    }

    @Override
    public DispensedDrug findById(int id){
        for(DispensedDrug drug : drugs){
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
