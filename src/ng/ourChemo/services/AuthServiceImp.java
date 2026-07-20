package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.utils.Mapper;

public class AuthServiceImp implements AuthService {
    UserRepositoryImpl userRepo = new UserRepositoryImpl();

    @Override
    public RegisterUserRequest registerChemist(RegisterUserRequest request){
        User foundUser = userRepo.findByUsername(request.getUserName());
        if(foundUser!=null){
            throw new IllegalArgumentException("username already exists");
        }
        User user = Mapper.mapToUser(request);
        userRepo.save(user);
        return request;
    }

    @Override
    public String login(String username, String password){
        return "login successful";
    }

    @Override
    public String logout(String username){
        return "Logged out successful";
    }
    @Override
    public int count(){
        return userRepo.count();
    }
}
