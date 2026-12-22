package services.purple_automation.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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

	private record Response(HttpStatusCode code, Object body) {}

	@PostMapping("register")
	private ResponseEntity<Response> register(@RequestBody RegisterRequest request) {
		try {
			String message = authService.handleRegister(request);
			return ResponseEntity.ok(new Response(HttpStatusCode.valueOf(200), message));
		} catch (IllegalArgumentException exception) {
			return ResponseEntity.badRequest().body(new Response(HttpStatusCode.valueOf(400), exception.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new Response(HttpStatus.valueOf(500), e.getMessage()));
		}
	}

	@PostMapping("login")
	private ResponseEntity<Response> login(@RequestBody LoginRequest request) {
		try {
			String message = authService.handleLogin(request);
			return ResponseEntity.ok().body(new Response(HttpStatusCode.valueOf(200), message));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new Response(HttpStatusCode.valueOf(500), e.getMessage()));
		}
	}
}
