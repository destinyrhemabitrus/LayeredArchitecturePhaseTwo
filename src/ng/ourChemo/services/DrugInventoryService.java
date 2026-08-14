package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.AddDrugRequest;
import ng.ourChemo.dtos.responses.AddDrugResponse;

public interface DrugInventoryService {

    AddDrugResponse addDrug(AddDrugRequest request);

    long count();
}
