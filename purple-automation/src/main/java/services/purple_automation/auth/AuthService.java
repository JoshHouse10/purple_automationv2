package services.purple_automation.auth;

import java.util.stream.Stream;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import services.purple_automation.tenant.*;

@Service
public class AuthService {

	private final SecurityConfig securityConfig;
	private final UserRepository userRepository;
	private final TenantRepository tenantRepository;
	private final CustomUserDetailsService customUserDetailsService;
	private final JwtUtil jwtUtil;

	public AuthService(
		SecurityConfig securityConfig,
		UserRepository userRepository,
		TenantRepository tenantRepository,
		CustomUserDetailsService customUserDetailsService,
		JwtUtil jwtUtil
	) {
		this.securityConfig = securityConfig;
		this.userRepository = userRepository;
		this.tenantRepository = tenantRepository;
		this.customUserDetailsService = customUserDetailsService;
		this.jwtUtil = jwtUtil;
	}

	private boolean isValidEmail(String email) {
		return (
			email != null &&
			email.matches(
				"^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$"
			)
		);
	}

	private void validateEmail(String email, Boolean existingCheck) {
		if (!isValidEmail(email)) {
			throw new IllegalArgumentException("please provide a valid email");
		}
		if (existingCheck) {
			if (userRepository.findByEmail(email) != null) {
				throw new IllegalArgumentException("user already exists with the provided email");
			}
		}
	}

	/*private void validateUsername(String username) {
		if (username == null || username.trim().isBlank()) {
			throw new IllegalArgumentException("please provide a valid username");
		}

		if (userRepository.findByUsername(username) != null) {
			throw new IllegalArgumentException("user already exists with the provided username");
		}
	}*/

	@Transactional
	public String handleRegister(RegisterRequest request) {
		String email = request.getEmail();
		validateEmail(email, true);

		//String username = request.getUsername();
		//validateUsername(username);

		String encodedPassword = securityConfig.passwordEncoder().encode(request.getPassword());

		User user = new User();
		user.setEmail(email);
		//user.setUsername(username);
		user.setPassword(encodedPassword);

		Tenant tenant = new Tenant();

		if (request.getJoinExistingTenant()) {
			//TODO
			return "not compatible yet";
		} else {
			TenantDto tenantDto = request.getTenant();
			tenant.setEmail(tenantDto.getEmail());
			tenant.setOrganisationName(tenantDto.getOrganisationName());
			tenant.setPhoneNumber(tenantDto.getPhoneNumber());
			tenant.setUsers(Stream.of(user).toList());
			tenantRepository.save(tenant);
			user.setRole(Role.ADMIN);
			user.setTenant(tenant);

			userRepository.save(user);
		}
		return user.getId() != null ? "user successfully registered" : "registration failed";
	}

	public String handleLogin(LoginRequest request) {
		String email = request.getEmail();
		validateEmail(email, false);

		User user = userRepository.findByEmail(email);
		if (user == null) {
			throw new RuntimeException("no user found");
		}
		String password = request.getPassword();

		if (!securityConfig.passwordEncoder().matches(password, user.getPassword())) {
			throw new RuntimeException("incorrect password");
		}

		return jwtUtil.generateToken(user.getEmail());
	}
}
