package com.maeva.demo.model;


/**
 * Prensente un utilisateur de l'application
 * cette classe appartient a la couche Model
 */

public class User {
     public Long id;
     public String name ;
     public String email ;

     
      // constructeur vide
     public User(){}

     /**
      * constructeur avec les parametre
      * @param id identifiant unique de l'utilisateur
      * @param name nom de l'utilisateur
      * @param email email de l'utilisateur
      */

     public User (Long id , String name , String email){
        this.name = name ;
        this.id = id ;
        this.email = email;
     }

     //getters et setters
     public Long getId(){ return id  ; }
     public void setId(Long id){ this.id = id; }

     public String getName(){ return name ;}
     public void setName(String name){ this.name = name; }

     public String getEmail(){ return email ;}
     public void setEmail(String email){ this.email = email; }


     /**
      * Retourner une presentation textuelle de l'utilisateur
      */

     //toString 
     @Override
     public String toString(){
      return "User {" + "id :" + id + " nom :"+ name + " email : " + email + " }" ;

     }
     
    
}
