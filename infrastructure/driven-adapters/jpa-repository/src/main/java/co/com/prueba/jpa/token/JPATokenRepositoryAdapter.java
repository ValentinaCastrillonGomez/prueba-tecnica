package co.com.prueba.jpa.token;

import co.com.prueba.jpa.helper.AdapterOperations;
import co.com.prueba.model.token.Token;
import co.com.prueba.model.token.gateways.TokenRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JPATokenRepositoryAdapter extends AdapterOperations<Token, TokenEntity, Long, JPATokenRepository>
        implements TokenRepository {

    public JPATokenRepositoryAdapter(JPATokenRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, Token.class));
    }

    @Override
    public Optional<Token> findByToken(String tokenStr) {
        return repository.findByToken(tokenStr).map(tokenEntity -> mapper.map(tokenEntity, Token.class));
    }
}
