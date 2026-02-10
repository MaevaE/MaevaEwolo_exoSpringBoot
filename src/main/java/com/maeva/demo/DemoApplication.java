
package com.maeva.demo ;

import java.util.List;

import com.maeva.demo.controller.UserController;
import com.maeva.demo.model.User;
import com.maeva.demo.repository.UserRepositoryImpl;
import com.maeva.demo.service.UserServiceImpl;


public class DemoApplication {

	public static void main(String[] args) {

		 // Initialisation des couches
        UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
        UserServiceImpl userServiceImpl = new UserServiceImpl(userRepositoryImpl);
        UserController userController = new UserController(userServiceImpl);

        // Création des utilisateurs
        User user1 = new User(1L, "maeva", "maevaewolo@gmail.com");
        User user2 = new User(2L, "sabine", "sabine@gmail.com");

        // Ajouter user1
        userController.addUser(user1);
        System.out.println("Après ajout de user1 :");
        printUsers(userController);

        // Ajouter user2
        userController.addUser(user2);
        System.out.println("Après ajout de user2 :");
        printUsers(userController);

        // Supprimer user1
        userController.deleteUser(1L);
        System.out.println("Après suppression de user1 :");
        printUsers(userController);

        // Récupérer user2 par id
        userController.getUser(2L);;
        

    }

    // Méthode utilitaire pour afficher tous les utilisateurs
    private static void printUsers(UserController userController) {
        userController.getAllUser();
        System.out.println("----------------------------------");

		
	}

}
