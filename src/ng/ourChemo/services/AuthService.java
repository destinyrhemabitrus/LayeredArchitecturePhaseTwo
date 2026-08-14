package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;

public interface AuthService {
    RegisterUserResponse registerChemist(RegisterUserRequest request);

    String login(LoginUserRequest request);

    String logout(LogoutUserRequest request);

    int count();
}
