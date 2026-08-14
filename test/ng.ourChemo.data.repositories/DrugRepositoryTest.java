package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DrugRepositoryTest {
    DrugRepositoryImpl drugRepository;
    @BeforeEach
    public void setup(){
        drugRepository = new DrugRepositoryImpl();
        drugRepository.deleteAll();
    }
    @Test
    public void drugRepositoryIsEmptyTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        assertEquals(0,drugRepo.count());
    }

    @Test
    public void saveOneDrug_countIsOneTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        drugRepo.save(drug1);
        assertEquals(1,drugRepo.count());
    }

    @Test
    public void saveTwoDrug_countIsTwoTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",100,5);
        drugRepo.save(drug1);
        drugRepo.save(drug2);
        assertEquals(2,drugRepo.count());
    }

    @Test
    public void save2Drugs_deleteOne_countIsOneTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",100,5);        drugRepo.save(drug1);
        drugRepo.save(drug2);
        drugRepo.delete(drug1);
        assertEquals(1,drugRepo.count());
    }

    @Test
    public void save3Drugs_deleteOne_countIsTwoTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",100,5);
        Drug drug3 = new Drug("Ibuprofen","Brufen",500,5);
        drugRepo.save(drug1);
        drugRepo.save(drug2);
        drugRepo.save(drug3);
        assertEquals(3,drugRepo.count());
    }


    @Test
    public void saveDrug_findDrugByIdReturnsDrugTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        drugRepo.save(drug1);
        assertEquals(drug1,drugRepo.findById(1));
    }

    @Test
    public void saveDrug_findDrugByBrandReturnsDrugTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        drugRepo.save(drug1);
        assertEquals(drug1,drugRepo.findByBrandName("panadol"));
    }

    @Test
    public void save2Drugs_findSecondDrugByIdReturnsDrugTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",100,5);
        drugRepo.save(drug1);
        drugRepo.save(drug2);
        assertEquals(drug2,drugRepo.findById(2));
    }

    @Test
    public void saveDrug_findDrugByName_returnsDrugTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        drugRepo.save(drug1);
        assertEquals(drug1,drugRepo.findDrugByName("Paracetamol"));
    }

    @Test
    public void saveDrug_findDrugByNameAndBrand_returnsDrugTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        drugRepo.save(drug1);
        assertEquals(drug1,drugRepo.findDrugByNameAndBrand("paracetamol","Panadol"));
    }

    @Test
    public void save3Drugs_findThirdDrugByName_returns3DrugTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",400,5);
        Drug drug3 = new Drug("Ibuprofen","Brufen",500,5);
        drugRepo.save(drug1);
        drugRepo.save(drug2);
        drugRepo.save(drug3);
        assertEquals(drug3,drugRepo.findDrugByName("iBuprofeN"));
    }

    @Test
    public void save3Drugs_deleteFirstDrug_countIsOneTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",400,5);
        Drug drug3 = new Drug("Ibuprofen","Brufen",500,5);
        drugRepo.save(drug1);
        drugRepo.save(drug2);
        drugRepo.save(drug3);
        drugRepo.delete(drug1);
        assertEquals(2,drugRepo.count());
        assertEquals(null, drugRepo.findDrugByName("paracetamol"));
    }

    @Test
    public void save3Drugs_deleteAll_countIsOTest(){
        DrugRepositoryImpl drugRepo = new DrugRepositoryImpl();
        Drug drug1 = new Drug("Paracetamol","panadol",100,5);
        Drug drug2 = new Drug("Metronidazole","flagyl",400,5);
        Drug drug3 = new Drug("Ibuprofen","Brufen",500,5);
        drugRepo.save(drug1);
        drugRepo.save(drug2);
        drugRepo.save(drug3);
        drugRepo.deleteAll();
        assertEquals(0,drugRepo.count());
    }

}
