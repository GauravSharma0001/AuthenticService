package authservice.repos;

import authservice.entities.RefreshTokens;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepo extends CrudRepository<RefreshTokens,Integer> {

    Optional<RefreshTokens> findByToken(String token);

}
