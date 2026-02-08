
package com.maeva.demo ;

import com.maeva.demo.controller.UserController;
import com.maeva.demo.model.User;
import com.maeva.demo.repository.UserRepositoryImpl;
import com.maeva.demo.service.UserServiceImpl;


public class DemoApplication {

	public static void main(String[] args) {

		UserRepositoryImpl userRepositoryImpl = new UserRepositoryImpl();
		UserServiceImpl userServiceImpl = new UserServiceImpl(userRepositoryImpl);
		UserController userController = new UserController(userServiceImpl);


		User user1 = new User(1L,"maeva","maevaewolo@gmail.com");
		User user2 = new User(2L, "sabine","sabine@gmail.com");

		userController.addUser(user1);
		userController.getAllUser();
		userController.addUser(user2);
		userController.getAllUser();
		userController.deleteUser(user1.id);
	
		
		

		
		




		
	}

}
