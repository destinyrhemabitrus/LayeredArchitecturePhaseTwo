package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

import java.util.ArrayList;

public class UserRepositoryImpl implements UserRepository{
    private static ArrayList<User> users = new ArrayList<User>();
    private static int count;

    @Override
    public int count() {
        return users.size();
    }

    @Override
    public User save(User user){
        if(newUser(user)){
            String username = user.getUsername().toLowerCase();
            user.setUserName(username);
            saveUser(user);
            return user;
        }else{
            User foundUser = findById(user.getId());
            users.remove(foundUser);
            users.add(user);
            return user;
        }

    }

    private void saveUser(User user) {
        user.setId(++count);
        users.add(user);
    }

    private boolean newUser(User user) {
        if(user.getId() == 0){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void delete(User user){
        users.remove(user);
    }

    @Override
    public User findById(int id){
        for(User user : users){
            if(user.getId() == id){
                return user;
            }
        }
        return null;
    }

    @Override
    public void deleteAll(){
        users.removeAll(users);
        count = 0;
    }

    @Override
    public User findByUsername(String username){
        for(User user : users){
            if(user.getUsername().equals(username.toLowerCase())){
                return user;
            }
        }
        return null;
    }

}
