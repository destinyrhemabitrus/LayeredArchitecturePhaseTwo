package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.utils.Mapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class UserReopsitoryTest {
    UserRepositoryImpl userRepository;
    @BeforeEach
    public void setup(){
        userRepository = new UserRepositoryImpl();
        userRepository.deleteAll();
    }
    @Test
    public void userRepositoryIsEmptyTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        assertEquals(0,userRepository.count());
    }

    @Test
    public void saveOneUser_countIsOneTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User user = Mapper.mapToUser(request);
        userRepository.save(user);
        assertEquals(1,userRepository.count());
    }

    @Test
    public void saveTwoUser_countIsTwoTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("Franklin");
        request2.setPassword("1239");
        request2.setFullName("Franklin Joe");
        User userTwo = Mapper.mapToUser(request2);

        userRepository.save(userOne);
        userRepository.save(userTwo);
        assertEquals(2,userRepository.count());
    }

    @Test
    public void saveTwoUser_findFirstUserById_returnsUser(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("Franklin");
        request2.setPassword("1239");
        request2.setFullName("Franklin Joe");
        User userTwo = Mapper.mapToUser(request2);

        userRepository.save(userOne);
        userRepository.save(userTwo);
        assertEquals(2,userRepository.count());
        assertEquals(userOne,userRepository.findById(1));
    }

    @Test
    public void saveNewUserWithoutId_saveMethod_assignIdAndSaves_findByIdReturnsNewlySavedUserTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        userRepository.save(userOne);
        assertEquals(userOne,userRepository.findById(1));
    }

    @Test
    public void saveUserWithExistingId_saveMethodUpdatesExistingUser_countIsOneTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        userRepository.save(userOne);
        userOne.setUserName("jazz");
        userRepository.save(userOne);
        assertEquals(1,userRepository.count());
    }

    @Test
    public void saveTwoUsers_updateSecondUser_countIsTwoTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("Franklin");
        request2.setPassword("1239");
        request2.setFullName("Franklin Joe");
        User userTwo = Mapper.mapToUser(request2);

        userRepository.save(userOne);
        userRepository.save(userTwo);
        userTwo.setUserName("Famous");
        userRepository.save(userTwo);
        assertEquals(2,userRepository.count());
    }

    @Test
    public void saveOneUser_deleteUser_countIsZeroTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        userRepository.save(userOne);
        assertEquals(1,userRepository.count());
        userRepository.delete(userOne);
        assertEquals(0,userRepository.count());

    }

    @Test
    public void saveTwoUsers_countIsTwo_deleteFirstUser_countIsOne_findSecondUserByIdReturnsSecondUserTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("Franklin");
        request2.setPassword("1239");
        request2.setFullName("Franklin Joe");
        User userTwo = Mapper.mapToUser(request2);

        userRepository.save(userOne);
        userRepository.save(userTwo);
        assertEquals(2,userRepository.count());
        userRepository.delete(userOne);
        assertEquals(1,userRepository.count());
        assertEquals(userTwo,userRepository.findById(2));
    }

    @Test
    public void saveTwoUsers_deleteAllUsers_countIs0Test(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);

        RegisterUserRequest request2 = new RegisterUserRequest();
        request2.setUserName("Franklin");
        request2.setPassword("1239");
        request2.setFullName("Franklin Joe");
        User userTwo = Mapper.mapToUser(request2);

        userRepository.save(userOne);
        userRepository.save(userTwo);
        userRepository.deleteAll();
        assertEquals(0,userRepository.count());

    }

    @Test
    public void saveOneUser_findUserByUsername_returnsUserTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);
        userRepository.save(userOne);
        assertEquals(userOne,userRepository.findByUsername("Rhema"));
    }

    @Test
    public void saveOneUser_findUserByUsernameWithNonExistingUsername_returnsNullTest(){
        //UserRepositoryImpl userRepository = new UserRepositoryImpl();
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUserName("Rhema");
        request.setPassword("1234");
        request.setFullName("Rhema Destiny");
        User userOne = Mapper.mapToUser(request);
        userRepository.save(userOne);
        assertNull(userRepository.findByUsername("Josh"));
    }

}
