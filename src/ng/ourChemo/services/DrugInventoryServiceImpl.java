package ng.ourChemo.services;

import ng.ourChemo.data.models.Batch;
import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.BatchRepository;
import ng.ourChemo.data.repositories.BatchRepositoryImpl;
import ng.ourChemo.data.repositories.DrugRepositoryImpl;
import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.utils.Mapper;

import java.time.LocalDate;

public class DrugInventoryServiceImpl implements DrugInventoryService{

    DrugRepositoryImpl drugRepository = new DrugRepositoryImpl();
    BatchRepositoryImpl batchRepository = new BatchRepositoryImpl();


    @Override
    public AddDrugResponse addDrug(AddDrugRequest request){
        Drug foundDrug = drugRepository.findDrugByNameAndBrand(request.getName(), request.getBrand());
        if(foundDrug != null){
            LocalDate expiryDate = LocalDate.parse(request.getExpiryDate());
            Batch batch = batchRepository.findBatchByDrugIdAndExpiryDate(foundDrug.getId(), expiryDate);
            if(batch != null){
                batch.setPurchaseQuantity(batch.getQuantityLeft() + request.getQuantity());
                batchRepository.save(batch);
                foundDrug.setQuantity(batch.getPurchaseQuantity());
                Drug updatedDrug = drugRepository.save(foundDrug);
                AddDrugResponse response = Mapper.mapToAddDrugResponse(updatedDrug);
                return response;
            }else{
                batch = Mapper.mapToBatch(request,foundDrug);
                batchRepository.save(batch);
                foundDrug.getBatches().add(batch);
                foundDrug.setQuantity(foundDrug.getQuantity() + request.getQuantity());
                foundDrug = drugRepository.save(foundDrug);
                AddDrugResponse response = Mapper.mapToAddDrugResponse(foundDrug);
                return response;
            }
        }else{

            Drug drug = Mapper.mapToDrug(request);
            Drug savedDrug = drugRepository.save(drug);
            Batch batch = Mapper.mapToBatch(request,savedDrug);
            batchRepository.save(batch);
            drug.getBatches().add(batch);
            savedDrug = drugRepository.save(drug);

            AddDrugResponse response = Mapper.mapToAddDrugResponse(savedDrug);
            return response;

        }

    }

    @Override
    public long count(){
        return drugRepository.count();
    }
}
