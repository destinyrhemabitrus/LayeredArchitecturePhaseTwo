package ng.ourChemo.controller;

import ng.ourChemo.data.models.User;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.services.AuthServiceImp;
import ng.ourChemo.utils.Mapper;

public class AuthControllers {
    private final AuthServiceImp authServiceImp = new AuthServiceImp();


    public RegisterUserResponse registerChemist(RegisterUserRequest request){
        return authServiceImp.registerChemist(request);
    }

    public String login(LoginUserRequest request){

        return authServiceImp.login(request);
    }

    public String logout(LogoutUserRequest request){
        return authServiceImp.logout(request);
    }

}
