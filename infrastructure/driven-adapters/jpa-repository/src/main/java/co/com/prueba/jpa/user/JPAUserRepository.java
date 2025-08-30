package co.com.prueba.jpa.user;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.Optional;

public interface JPAUserRepository extends CrudRepository<UserEntity, Long>, QueryByExampleExecutor<UserEntity> {
    Optional<UserEntity> findByEmail(String email);

}
