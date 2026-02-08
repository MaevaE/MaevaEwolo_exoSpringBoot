package com.maeva.demo.service;
import com.maeva.demo.model.User;
import java.util.*;

/**
 * Couche Service : Interface UserService qui contient la logique métier.
 */

public interface UserService {

    void addUser(User user);

    User getUser(Long id);

    List<User> getAllUser();

    void deleteUser(Long id);
    
}
