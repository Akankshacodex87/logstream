
package logstream.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import logstream.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}