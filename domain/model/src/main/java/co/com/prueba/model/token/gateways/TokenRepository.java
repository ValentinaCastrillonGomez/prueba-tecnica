package co.com.prueba.model.token.gateways;

import co.com.prueba.model.token.Token;

import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findByToken(String tokenStr);

    Token save(Token token);
}
