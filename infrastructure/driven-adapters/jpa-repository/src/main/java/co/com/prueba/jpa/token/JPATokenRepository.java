package co.com.prueba.jpa.token;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.Optional;

public interface JPATokenRepository extends CrudRepository<TokenEntity, Long>, QueryByExampleExecutor<TokenEntity> {

    Optional<TokenEntity> findByToken(String token);
}
