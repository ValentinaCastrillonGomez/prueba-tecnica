package co.com.prueba.email;

import co.com.prueba.model.generator.gateways.EnvioRepository;
import co.com.prueba.model.token.Token;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Repository;

import java.util.Properties;

@Repository
public class EnvioCorreo implements EnvioRepository {

    private final String remitente = "valentina.castrillon.gomez@gmail.com";
    private final String clave = "ppnbjvbfbtnkcsab";
    private final String smtpHost = "smtp.gmail.com";
    private final String smtpPort = "587";

    @Override
    public void enviar(Token token, String urlString) {
        String url = "http://localhost:8080/"+ urlString;
        Properties props = new Properties();
        props.put("mail.smtp.host", smtpHost);
        props.put("mail.smtp.port", smtpPort);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(remitente, clave);
            }
        });
        try {
            Message mensaje = new MimeMessage(session);
            mensaje.setFrom(new InternetAddress(remitente));
            mensaje.setRecipients(Message.RecipientType.TO, InternetAddress.parse(token.getEmail()));
            mensaje.setSubject("Activa tu cuenta");
            mensaje.setText("Hola,\n\nHaz clic en el siguiente enlace para activar tu cuenta:\n" + url);

            Transport.send(mensaje);
        } catch (MessagingException e) {
            throw new RuntimeException("Error al enviar el correo", e);
        }
    }
}