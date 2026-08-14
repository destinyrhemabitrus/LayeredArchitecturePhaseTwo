package ng.ourChemo.controller;

import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;
import ng.ourChemo.services.DrugInventoryServiceImpl;

public class DrugInventoryControllers {
    private final DrugInventoryServiceImpl drugInventoryService = new DrugInventoryServiceImpl();

    public AddDrugResponse addDrug(AddDrugRequest request){
        return drugInventoryService.addDrug(request);
    }
}
