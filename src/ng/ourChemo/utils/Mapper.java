package ng.ourChemo.utils;

import ng.ourChemo.data.models.Batch;
import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.models.User;
import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;

import java.time.LocalDate;

public class Mapper {

    public static User mapToUser(RegisterUserRequest request){
        User user = new User();
        user.setUserName(request.getUserName());
        user.setPassword(request.getPassword());
        user.setFullname(request.getFullName());
        return user;
    }

    public static Drug mapToDrug(AddDrugRequest request) {
        Drug drug = new Drug(request.getName(),request.getBrand(),request.getSellingPrice(),request.getQuantity());
        return drug;
    }

    public static AddDrugResponse mapToAddDrugResponse(Drug savedDrug) {
        AddDrugResponse addDrugResponse = new AddDrugResponse();
        addDrugResponse.setDrugName(savedDrug.getName());
        addDrugResponse.setId(savedDrug.getId());
        addDrugResponse.setQuantity(savedDrug.getQuantity());
        return addDrugResponse;
    }

    public static Batch mapToBatch(AddDrugRequest request,Drug drug) {
        Batch batch = new Batch();
        batch.setDrugId(drug.getId());
        batch.setCostPrice(request.getCostPrice());
        batch.setPurchaseQuantity(request.getQuantity());
        batch.setQuantityLeft(batch.getPurchaseQuantity());
        LocalDate manufacturingDate = LocalDate.parse(request.getManufacturingDate());
        batch.setManufacturingDate(manufacturingDate);
        LocalDate expiryDate = LocalDate.parse(request.getExpiryDate());
        batch.setExpiryDate(expiryDate);
        return batch;
    }

    public static RegisterUserResponse mapToRegisterUserResponse(User user) {
        RegisterUserResponse registerUserResponse = new RegisterUserResponse();
        registerUserResponse.setId(user.getId());
        registerUserResponse.setFullName(user.getFullname());
        registerUserResponse.setUserName(user.getUsername());
        return registerUserResponse;
    }
}
