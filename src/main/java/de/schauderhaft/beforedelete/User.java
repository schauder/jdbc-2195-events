package de.schauderhaft.beforedelete;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

public class User {

	@Id
	Long userId;
	String email;
	String password;
	@Version
	Integer version;

}
