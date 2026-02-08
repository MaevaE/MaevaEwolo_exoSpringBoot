package com.maeva.demo.repository;
import java.util.List;

import com.maeva.demo.model.User;
import java.util.*;

/**
 * Implémentation de UserRepository.
 * Utilise une Map pour stocker les utilisateurs en mémoire.
 */

public class UserRepositoryImpl implements UserRepository {

    public Map<Long,User> users = new HashMap<>();

    @Override
     public void save (User user){

        users.put(user.getId(), user);

     }

     @Override
    public List<User> fillAll(){

        return new ArrayList<>(users.values()) ;

    }

    @Override
    public void delete(Long id){

        users.remove(id);

    }

    @Override
   public Optional<User> fillById(Long id){

        return Optional.ofNullable(users.get(id));

    }
    
}
