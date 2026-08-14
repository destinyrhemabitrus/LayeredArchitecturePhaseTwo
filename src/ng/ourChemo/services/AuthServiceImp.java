package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.utils.Mapper;

public class AuthServiceImp implements AuthService {
    UserRepositoryImpl userRepo = new UserRepositoryImpl();

    @Override
    public RegisterUserResponse registerChemist(RegisterUserRequest request){
        User foundUser = userRepo.findByUsername(request.getUserName());
        if(foundUser!=null){
            throw new IllegalArgumentException("username already exists");
        }
        User user = Mapper.mapToUser(request);
        user = userRepo.save(user);
        RegisterUserResponse response = Mapper.mapToRegisterUserResponse(user);
        return response;
    }

    @Override
    public String login(LoginUserRequest request){
        User foundUser = userRepo.findByUsername(request.getUsername());
        if(foundUser == null){
            throw new IllegalArgumentException("Invalid username");
        }
        if(!foundUser.getPassword().equals(request.getPassword())){
            throw new IllegalArgumentException("Invalid password");
        }
        foundUser.logIn();
        return "login successful";
    }

    @Override
    public String logout(LogoutUserRequest request){
        User foundUser = userRepo.findByUsername(request.getUsername());
        if(foundUser != null){
            foundUser.logOut();
        }
        return "Logged out successful";
    }
    @Override
    public int count(){
        return userRepo.count();
    }
}
