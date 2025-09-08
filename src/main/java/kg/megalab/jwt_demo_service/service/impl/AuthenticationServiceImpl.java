package kg.megalab.jwt_demo_service.service.impl;

import kg.megalab.jwt_demo_service.dto.JwtAuthenticationResponse;
import kg.megalab.jwt_demo_service.dto.SignUpRequest;
import kg.megalab.jwt_demo_service.enums.UserRole;
import kg.megalab.jwt_demo_service.model.User;
import kg.megalab.jwt_demo_service.service.AuthenticationService;
import kg.megalab.jwt_demo_service.service.JwtService;
import kg.megalab.jwt_demo_service.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {


    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationServiceImpl(UserService userService, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }


    @Override
    public JwtAuthenticationResponse singUp(SignUpRequest signUpRequest) {
        User user = User
                .builder()
                .username(signUpRequest.getUsername())
                .password(passwordEncoder.encode(signUpRequest.getPassword()))
                .email(signUpRequest.getEmail())
                .role(UserRole.USER)
                .build();

        userService.save(user);

        String jwt = jwtService.generateToken(user);
        return new JwtAuthenticationResponse(jwt);
    }
}
