package co.com.prueba.jpa.user;

import co.com.prueba.jpa.helper.AdapterOperations;
import co.com.prueba.model.user.User;
import co.com.prueba.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JPAUserRepositoryAdapter extends AdapterOperations<User, UserEntity, Long, JPAUserRepository>
implements UserRepository
{

    public JPAUserRepositoryAdapter(JPAUserRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d,User.class));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(tokenEntity -> mapper.map(tokenEntity, User.class));
    }
}
