package ng.ourChemo.dtos.responses;

public class RegisterUserResponse {
    private int id;
    private String fullName;
    private String userName;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public String toString() {
        return "RegisterUserResponse{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
