package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

import java.util.ArrayList;

public class DrugRepositoryImpl implements DrugRepository{
    private static ArrayList<Drug> drugs = new ArrayList<Drug>();
    private static int count;

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public Drug save(Drug drug){
        if(newDrug(drug)){
            String drugName = drug.getName().toLowerCase();
            drug.setName(drugName);
            String brandName = drug.getBrand().toLowerCase();
            drug.setBrand(brandName);
            saveDrug(drug);
            return drug;
        }else{
            Drug foundDrug = findById(drug.getId());
            drugs.remove(foundDrug);
            drugs.add(drug);
            return drug;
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
        count = 0;
    }

    @Override
    public Drug findDrugByName(String drugName){
        for(Drug drug: drugs){
            if(drug.getName().equals(drugName.toLowerCase())){
                return drug;
            }
        }
        return null;
    }

    @Override
    public Drug findByBrandName(String brandName) {
        for(Drug drug: drugs){
            if(drug.getBrand().equals(brandName.toLowerCase())){
                return drug;
            }
        }
        return null;
    }

    public Drug findDrugByNameAndBrand(String drugName,String brandName){
        for(Drug drug: drugs){
            if(drug.getBrand().equals(brandName.toLowerCase()) && drug.getName().equals(drugName.toLowerCase())){
                return drug;
            }
        }
        return null;
    }

}
