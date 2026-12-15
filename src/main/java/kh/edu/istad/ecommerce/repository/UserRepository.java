package kh.edu.istad.ecommerce.repository;


import kh.edu.istad.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface UserRepository extends JpaRepository<User, UUID> {
  // return true if username exists, return false otherwise
    boolean existsByUsername(String username);
  // SELECT * FROM user WHRE sername = ?
    Optional<User> findByUsername(String username);
    List<User>findAllByFullName(String fullname);
    Optional<User> findUserByUsernameAndPassword(String username, String password);
}
