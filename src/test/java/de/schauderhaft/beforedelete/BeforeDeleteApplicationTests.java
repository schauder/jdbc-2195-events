package de.schauderhaft.beforedelete;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
class BeforeDeleteApplicationTests {

	@Autowired
	UserRepository userRepository;

	@Autowired
	LoggingEventListener listener;

	@Test
	void contextLoads() {

		User user = new User();
		user.email = "jens@company.com";
		user.password = "wonttellyou";
		userRepository.save(user);
		userRepository.deleteByUserId(user.userId);

		assertThat(listener.log).hasSize(2);
		assertThat(listener.log.get(0)).startsWith("save");
		assertThat(listener.log.get(1)).startsWith("delete");
	}

}
