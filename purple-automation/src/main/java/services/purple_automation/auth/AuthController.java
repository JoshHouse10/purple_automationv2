package services.purple_automation.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    private record RegisterResponse(String code, String message) {}

    @PostMapping("register")
    private ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request) {

        try {
            String message = authService.handleRegister(request);
            return ResponseEntity.ok(new RegisterResponse("success", message));
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(new RegisterResponse("error", exception.getMessage()));
        }
    }
}
