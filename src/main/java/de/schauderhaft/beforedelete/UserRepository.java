package de.schauderhaft.beforedelete;

import org.springframework.data.repository.Repository;

public interface UserRepository extends Repository<User, Long> {

  void save(User user);

  void deleteByUserId(Long userId);

}
