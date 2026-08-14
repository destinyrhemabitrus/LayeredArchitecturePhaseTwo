package ng.ourChemo.data.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.services.AuthServiceImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceImpTest {
    UserRepositoryImpl user;
    @BeforeEach
    public void setup(){
        user = new UserRepositoryImpl();
        user.deleteAll();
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

    @Test
    public void registerTwoChemist_countIsTwoTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("James");
        request2.setPassword("1234");
        request2.setFullName("James Oga");
        authService.registerChemist(request2);
        assertEquals(2,user.count());
    }

    @Test
    public void registerChemist_loginChemist_loginReturnsLoginSuccessful_isLoggedInIsTrueTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());

        LoginUserRequest loginRequest = new LoginUserRequest();
        loginRequest.setUsername("Rhema");
        loginRequest.setPassword("1234");
        assertEquals("login successful",authService.login(loginRequest));
        User foundUser = user.findByUsername(loginRequest.getUsername());
        assertTrue(foundUser.isLoggedIn());
    }

    @Test
    public void registerChemist_loginChemistWithInvalidUserName_throwExceptionTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());

        LoginUserRequest loginRequest = new LoginUserRequest();
        loginRequest.setUsername("hema");
        loginRequest.setPassword("1234");
        assertThrows(IllegalArgumentException.class,()-> authService.login(loginRequest),"Invalid username");
    }

    @Test
    public void registerChemist_loginChemistWithInvalidPassword_throwExceptionTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());

        LoginUserRequest loginRequest = new LoginUserRequest();
        loginRequest.setUsername("Rhema");
        loginRequest.setPassword("12934");
        assertThrows(IllegalArgumentException.class,()-> authService.login(loginRequest),"Invalid password");
    }

    @Test
    public void registerChemist_loginChemist_logOutChemist_logoutReturnsLoggedOutSucceful_isLoggedInReturnsFalseTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());

        LoginUserRequest loginRequest = new LoginUserRequest();
        loginRequest.setUsername("Rhema");
        loginRequest.setPassword("1234");
        assertEquals("login successful",authService.login(loginRequest));

        LogoutUserRequest requestLogout = new LogoutUserRequest();
        requestLogout.setUsername("Rhema");
        assertEquals("Logged out successful",authService.logout(requestLogout));
        User foundUser = user.findByUsername(requestLogout.getUsername());
        assertFalse(foundUser.isLoggedIn());
    }

    @Test
    public void registerChemist_logOutChemist_throwsExceptionTest(){
        AuthServiceImp authService = new AuthServiceImp();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        authService.registerChemist(request);
        assertEquals(1,user.count());


        LogoutUserRequest requestLogout = new LogoutUserRequest();
        requestLogout.setUsername("Rhema");
        assertThrows(IllegalArgumentException.class,()->authService.logout(requestLogout),"User is not currently logged in");
    }

}
