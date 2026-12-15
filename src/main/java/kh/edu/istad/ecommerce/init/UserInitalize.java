package kh.edu.istad.ecommerce.init;

import kh.edu.istad.ecommerce.model.User;
import kh.edu.istad.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserInitalize implements CommandLineRunner {
    private final UserRepository userRepository;
    @Override
    public void run(String... args) throws Exception {

        if(userRepository.count() == 0){
            User userEntity = new User();
            userEntity.setId(UUID.randomUUID());
            userEntity.setFullName("Administrator");
            userEntity.setUsername("admin");
            userEntity.setPassword("admin123");

            userRepository.save(userEntity);
        }

    }
}
