package co.com.prueba.api;
import co.com.prueba.api.dto.ActiveRequest;
import co.com.prueba.api.dto.RegisterRequest;
import co.com.prueba.api.dto.ResetRequest;
import co.com.prueba.usecase.user.UserUseCase;
import co.com.prueba.usecase.user.dto.RegistroResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * API Rest controller.
 * 
 * Example of how to declare and use a use case:
 * <pre>
 * private final MyUseCase useCase;
 * 
 * public String commandName() {
 *     return useCase.execute();
 * }
 * </pre>
 */
@RestController
@RequestMapping(value = "/user", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class UserController {

    private final UserUseCase userUseCase;

    @PostMapping("/save")
    public RegistroResponse registrar(@RequestBody RegisterRequest request) {
        return userUseCase.registrarUsuario(request.getNombreCompleto(), request.getEmail());
    }

    @GetMapping("/active")
    public void active(@RequestParam("token") String token) {
        userUseCase.activarUsuario(token);
    }

    @PostMapping("/recover")
    public void solicitarRecuperacion(@RequestParam("email") String email) {
        userUseCase.solicitarRecuperacion(email);
    }

    @PostMapping("/reset")
    public void resetPassword(@RequestParam("token") String token, @RequestBody ResetRequest request) {
        userUseCase.recuperarPassword(token, request.getNewPassword());
    }
}
