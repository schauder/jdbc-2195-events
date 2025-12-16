package de.schauderhaft.beforedelete;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BeforeDeleteApplicationTests {

	@Autowired
	UserRepository userRepository;

	@Test
	void contextLoads() {
		User user = new User();
		user.email = "jens@company.com";
		user.password = "wonttellyou";
		userRepository.save(user);
		userRepository.delete(user);
	}

}
