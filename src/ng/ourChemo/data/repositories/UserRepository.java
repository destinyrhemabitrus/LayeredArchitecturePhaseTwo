package ng.ourChemo.data.repositories;
import ng.ourChemo.data.models.User;

public interface UserRepository {
    int count();

    User save(User user);

    void delete(User user);

    void deleteAll();

    User findById(int id);

    User findByUsername(String username);
}
