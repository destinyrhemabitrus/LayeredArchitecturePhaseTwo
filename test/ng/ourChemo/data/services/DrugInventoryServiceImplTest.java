package ng.ourChemo.data.services;

import ng.ourChemo.data.models.Batch;
import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.BatchRepository;
import ng.ourChemo.data.repositories.BatchRepositoryImpl;
import ng.ourChemo.data.repositories.DrugRepositoryImpl;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.services.AuthServiceImp;
import ng.ourChemo.services.DrugInventoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DrugInventoryServiceImplTest {

    private void registerAndLoginChemist() {
        registerChemist();
        loginChemist();
    }

    private void loginChemist() {
        AuthServiceImp authService = new AuthServiceImp();
        LoginUserRequest loginRequest = new LoginUserRequest();
        loginRequest.setUsername("Rhema");
        loginRequest.setPassword("123");
        authService.login(loginRequest);
    }

    private void registerChemist() {
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest regUser = new RegisterUserRequest();
        regUser.setUserName("Rhema");
        regUser.setPassword("123");
        regUser.setFullName("Rhema Destiny");
        authService.registerChemist(regUser);
    }

    UserRepositoryImpl userRepo;
    BatchRepositoryImpl batchRepository;
    DrugRepositoryImpl drugRepository;
    @BeforeEach
    public void setup(){
        userRepo = new UserRepositoryImpl();
        userRepo.deleteAll();

        batchRepository = new BatchRepositoryImpl();
        batchRepository.deleteAll();

        drugRepository = new DrugRepositoryImpl();
        drugRepository.deleteAll();
    }

    @Test
    public void drugCountIsZeroTest(){
        registerAndLoginChemist();
        DrugInventoryServiceImpl drugInventoryService = new DrugInventoryServiceImpl();
        assertEquals(0,drugInventoryService.count());
    }

    @Test
    public void batchCountIsZeroTest(){
        assertEquals(0,batchRepository.count());
    }


    @Test
    public void addDrug_drugCountIsOneTest(){
        registerAndLoginChemist();
        DrugInventoryServiceImpl drugInventoryService = new DrugInventoryServiceImpl();
        AddDrugRequest addDrugReq = new AddDrugRequest();
        addDrugReq.setName("Paracetamol");
        addDrugReq.setBrand("Panadol");
        addDrugReq.setSellingPrice(200);
        addDrugReq.setCostPrice(100);
        addDrugReq.setQuantity(10);
        addDrugReq.setManufacturingDate("2026-08-06");
        addDrugReq.setExpiryDate("2026-10-24");
        drugInventoryService.addDrug(addDrugReq);
        assertEquals(1,drugRepository.count());
    }

    @Test
    public void addDrug_drugCountIsOne_BatchCountIsOneTest(){
        registerAndLoginChemist();
        DrugInventoryServiceImpl drugInventoryService = new DrugInventoryServiceImpl();
        AddDrugRequest addDrugReq = new AddDrugRequest();
        addDrugReq.setName("Paracetamol");
        addDrugReq.setBrand("Panadol");
        addDrugReq.setSellingPrice(200);
        addDrugReq.setCostPrice(100);
        addDrugReq.setQuantity(10);
        addDrugReq.setManufacturingDate("2026-08-06");
        addDrugReq.setExpiryDate("2026-10-24");
        drugInventoryService.addDrug(addDrugReq);
        assertEquals(1,drugRepository.count());
        assertEquals(1,batchRepository.count());
        //        Verifying drug content
        Drug drug = drugRepository.findDrugByNameAndBrand("Paracetamol","Panadol");
        assertEquals("paracetamol",drug.getName());
        assertEquals(200,drug.getSellingPrice());
        assertEquals(10,drug.getQuantity());
        //      Verifying the batches inside of drug
        ArrayList<Batch> batches= drug.getBatches();
        assertEquals(batches,drug.getBatches());
        Batch availableBatch = batchRepository.findBatchByDrugIdAndExpiryDate(1,LocalDate.parse("2026-10-24"));
        assertTrue(batches.contains(availableBatch));
        //        Verifying batch content
        LocalDate expiryDate = LocalDate.parse(addDrugReq.getExpiryDate());
        Batch batch = batchRepository.findBatchByDrugIdAndExpiryDate(1,expiryDate);
        assertEquals(1,batch.getId());
        assertEquals(1,batch.getDrugId());
        assertEquals(100,batch.getCostPrice());
        assertEquals(10,batch.getPurchaseQuantity());
        assertEquals(10,batch.getQuantityLeft());
        LocalDate manufactureDate = LocalDate.parse(addDrugReq.getManufacturingDate());
        assertEquals(manufactureDate,batch.getManufacturingDate());
    }

    @Test
    public void addTwoDrugs_drugCountIsTwo_BatchCountIsTwoTest(){
        registerAndLoginChemist();
        DrugInventoryServiceImpl drugInventoryService = new DrugInventoryServiceImpl();
        AddDrugRequest addDrugReq = new AddDrugRequest();
        addDrugReq.setName("Paracetamol");
        addDrugReq.setBrand("Panadol");
        addDrugReq.setSellingPrice(200);
        addDrugReq.setCostPrice(100);
        addDrugReq.setQuantity(10);
        addDrugReq.setManufacturingDate("2026-08-06");
        addDrugReq.setExpiryDate("2026-10-24");
        drugInventoryService.addDrug(addDrugReq);

        AddDrugRequest addDrugReqTwo = new AddDrugRequest();
        addDrugReqTwo.setName("Artemether");
        addDrugReqTwo.setBrand("Coartem");
        addDrugReqTwo.setSellingPrice(500);
        addDrugReqTwo.setCostPrice(300);
        addDrugReqTwo.setQuantity(20);
        addDrugReqTwo.setManufacturingDate("2026-04-16");
        addDrugReqTwo.setExpiryDate("2026-12-25");
        drugInventoryService.addDrug(addDrugReqTwo);
        assertEquals(2,drugRepository.count());
        assertEquals(2,batchRepository.count());
//        Verifying whether the contents of the added drug in Drug repository is in tandem with the inputted
        Drug drug = drugRepository.findDrugByName("paracetamol");
        assertEquals(1,drug.getBatches().size());
        assertEquals("paracetamol",drug.getName());
        assertEquals("panadol",drug.getBrand());
        assertEquals(200,drug.getSellingPrice());
        //        Verifying whether the contents of the added batch in Batch repository is in tandem with the inputted
        Batch batch = batchRepository.findById(1);
        assertEquals(100,batch.getCostPrice());
        assertEquals(10,batch.getPurchaseQuantity());
    }

    @Test
    public void addTwoDrugsWithSameNameBrandAndExpiryDate_drugCountIsOneBatchCountIsOne_QuantityIncreaseTest(){
        registerAndLoginChemist();
        DrugInventoryServiceImpl drugInventoryService = new DrugInventoryServiceImpl();
        AddDrugRequest addDrugReq1 = new AddDrugRequest();
        addDrugReq1.setName("Paracetamol");
        addDrugReq1.setBrand("Panadol");
        addDrugReq1.setSellingPrice(200);
        addDrugReq1.setCostPrice(100);
        addDrugReq1.setQuantity(10);
        addDrugReq1.setManufacturingDate("2026-08-06");
        addDrugReq1.setExpiryDate("2026-10-24");
        drugInventoryService.addDrug(addDrugReq1);

        AddDrugRequest addDrugReq2 = new AddDrugRequest();
        addDrugReq2.setName("Paracetamol");
        addDrugReq2.setBrand("Panadol");
        addDrugReq2.setSellingPrice(200);
        addDrugReq2.setCostPrice(100);
        addDrugReq2.setQuantity(10);
        addDrugReq2.setManufacturingDate("2026-08-06");
        addDrugReq2.setExpiryDate("2026-10-24");
        drugInventoryService.addDrug(addDrugReq2);

        assertEquals(1,drugRepository.count());
        assertEquals(1,batchRepository.count());

        //        Verifying drug content
        Drug drug = drugRepository.findDrugByName("paracetamol");
        assertEquals(1,drug.getBatches().size());
        assertEquals("paracetamol",drug.getName());
        assertEquals("panadol",drug.getBrand());
        assertEquals(200,drug.getSellingPrice());
        assertEquals(20,drug.getQuantity());
        //        Verifying batch content
        Batch batch = batchRepository.findById(1);
        assertEquals(100,batch.getCostPrice());
        assertEquals(1,batch.getDrugId());
        assertEquals(20,batch.getPurchaseQuantity());
        assertEquals(20,batch.getQuantityLeft());
        //assertEquals(20,batch.getPurchaseQuantity());
        LocalDate manufactureDate = LocalDate.parse(addDrugReq2.getManufacturingDate());
        assertEquals(manufactureDate,batch.getManufacturingDate());
        LocalDate expiryDate = LocalDate.parse(addDrugReq2.getExpiryDate());
        assertEquals(expiryDate,batch.getExpiryDate());

    }

}
