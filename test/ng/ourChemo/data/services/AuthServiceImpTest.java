package ng.ourChemo.data.services;

import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.services.AuthServiceImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AuthServiceImpTest {
    UserRepositoryImpl user;
    @BeforeEach
    public void setup(){
        user = new UserRepositoryImpl();
    }

    @Test
    public void registerChemist_countIsOneTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");

        authService.registerChemist(request);
        assertEquals(1,user.count());
    }

    @Test
    public void registerTwoChemistwithSameUsername_throwsException(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("Rhema");
        request2.setPassword("1234");
        request2.setFullName("Rhema Destiny");
        assertThrows(IllegalArgumentException.class,()->authService.registerChemist(request2),"Username already exists");

    }


}
