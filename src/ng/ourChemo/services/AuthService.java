package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.RegisterUserRequest;

public interface AuthService {
    RegisterUserRequest registerChemist(RegisterUserRequest request);

    String login(String username, String password);

    String logout(String username);
    int count();
}
