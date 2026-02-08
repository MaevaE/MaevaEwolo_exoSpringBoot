package com.maeva.demo.service;
import java.util.List;


import com.maeva.demo.model.User;
import com.maeva.demo.repository.UserRepository;

/**
 * Implémentation de UserService.
 */


public class UserServiceImpl implements UserService {

    public final UserRepository userRepository;


     /**
     * Injection du repository.
     */
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }


    @Override
    public void addUser(User user){

        if(user.getId() == null){

            throw new  IllegalArgumentException("l'id est obligatoire");
        } else {
            userRepository.save(user);
        }


    }


    @Override
    public List<User> getAllUser(){
        return userRepository.fillAll();
    }


    @Override
    public void deleteUser(Long id){
        userRepository.delete(id);
    }
    

    @Override
    public User getUser(Long id){
       return  userRepository.fillById(id)
       .orElseThrow(() -> new IllegalArgumentException("utilisateur introuvable"));
    }
    

}
