package com.maeva.demo.controller;

import com.maeva.demo.model.User;
import com.maeva.demo.service.UserService;


/**
 * Contrôleur utilisateur.
 * Simule des actions via la console.
 */

public class UserController {

    public final UserService userService;

    public UserController(UserService userService){

        this.userService = userService ;
    }

    public void addUser(User user){
        userService.addUser(user);
        System.out.println("l'utilisateur"+user.getName()+"a ete ajouter");
    }

    public void deleteUser(Long id){
        userService.deleteUser(id);
        System.out.println("l'utilisateur id ="+id+" a ete supprimer");
    }

    public void getUser(Long id){

        try {
            User user = userService.getUser(id);
            System.out.println("l'utilisateur:"+user+" trouve");
        } catch (Exception e) {
            System.err.println("utilisateur "+ id + "non trouve");
        }

    }

    public void getAllUser(){
        System.out.println(" Tous les utilisateur sont :" +userService.getAllUser());
    }
    

}
