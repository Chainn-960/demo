package Auth.demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Auth.demo.entity.userEntity;

@Repository
public interface UserRepository extends JpaRepository<userEntity, Long> {
    Optional<userEntity> findByEmail(String email);
    Optional<userEntity> findByUsername(String username);
}
