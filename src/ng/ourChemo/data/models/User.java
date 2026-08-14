package ng.ourChemo.data.models;

public class User {
    private String userName;
    private String password;
    private String fullName;
    private int id;
    private boolean isLoggedIn = false;

    //Due to all args issues as DTO has been introduced
//    public User(String userName,String password, String fullName){
//        this.userName = userName;
//        this.password = password;
//        this.fullName = fullName;
//    }

    public String getUsername(){
        return userName;
    }
    public String getPassword(){
        return password;
    }
    public int getId(){
        return id;
    }
    public void setUserName(String userName){
        this.userName = userName;
    }
    public void setPassword(String password){
        this.password = password;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setFullname(String fullName){
        this.fullName = fullName;
    }

    public String getFullname(){
        return fullName;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }
    public void logIn(){
        isLoggedIn = true;
    }
    public void logOut(){
        if (!this.isLoggedIn) {
            throw new IllegalArgumentException("User is not currently logged in");
        }
        isLoggedIn = false;
    }
}
