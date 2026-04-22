package com.aastha;

import com.aastha.Repo.ContactUsRepo;
import com.aastha.entity.ContactUsEntity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

	ConfigurableApplicationContext context =	SpringApplication.run(Application.class, args);

		ContactUsRepo bean=context.getBean(ContactUsRepo.class);
	ContactUsEntity entity=new ContactUsEntity();
 		entity.setName("Rasha");
		entity.setPhno("9869830700");
		entity.setEmail("rasha99sharma@gmail.com");
		bean.save(entity);
	}

}
