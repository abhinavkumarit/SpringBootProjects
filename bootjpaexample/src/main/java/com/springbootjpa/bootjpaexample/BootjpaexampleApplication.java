package com.springbootjpa.bootjpaexample;

import java.util.List;
import java.util.ListIterator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.springbootjpa.bootjpaexample.Dao.UserRepositary;
import com.springbootjpa.bootjpaexample.Entity.User;

@SpringBootApplication
public class BootjpaexampleApplication {

	public static void main(String[] args) {
		// System.out.println("Hello worlds");
		ApplicationContext context= SpringApplication.run(BootjpaexampleApplication.class, args);
		UserRepositary repositary=context.getBean(UserRepositary.class);
		// ** Save a data **
		// User user=new User();
		// user.setUserName("adity");
		// user.setStatus("I am Java ");
		// user.setCity("Btps");
		// user.setSal(13223);
		// User user2=repositary.save(user);
		// System.out.println(user2);


		// ** Find user by id **
		// User u=repositary.findById(1).orElse(null);
		// System.out.println(u);

		// ** Fetch all the user **
		// List<User>u=repositary.findAll();
		// ListIterator<User>iterator=u.listIterator();
		// while (iterator.hasNext()) {
		// 	System.out.println(iterator.next());
		// }
		

		// ** Update the User **
		// User u=repositary.findById(1).orElse(null);
		// u.setCity("GOMEA");
		// User u2=repositary.save(u);
		// System.out.println(u2);


		// ** Delete the User by id **
		// repositary.deleteById(2);

		// ** Find by the city name **
		    // Custom methods
		repositary.findByCity("GOMEA")
            .forEach(System.out::println);
	}

	

	
}


