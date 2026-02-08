package com.maeva.demo.repository ;

import com.maeva.demo.model.User;
import java.util.*;

/**
 * Interface Repository pour la gestion des utilisateurs.
 * Elle definit les operations de base (CRUD).
 */

public interface UserRepository {


    /**
     * Sauvegarde un utilisateur.
     */
     void save (User user);


    /**
     * Retourne tous les utilisateurs.
     */
     List<User> fillAll();


    /**
     * Supprime un utilisateur par son identifiant.
     */
     void delete(Long id);
     
    

     /**
     * Recherche un utilisateur par son identifiant.
     *
     * @param id identifiant de l'utilisateur
     * @return Optional contenant l'utilisateur s'il existe
     */
// lorsque l'on fait une requete dans UserRepository , l'utilisateur peut exister ou pas et dans le cas ou il n'exixte pas on a une erreur nullpointerException , c'est pour pallier a cette erreur qu el'on utilise le Optional .
    Optional<User> fillById(Long id);

}