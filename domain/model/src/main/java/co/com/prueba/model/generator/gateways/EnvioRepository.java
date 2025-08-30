package co.com.prueba.model.generator.gateways;

import co.com.prueba.model.token.Token;

public interface EnvioRepository {
    void enviar(Token token, String urlString);
}
