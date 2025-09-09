package kg.megalab.jwt_demo_service.service.impl;

import kg.megalab.jwt_demo_service.dto.JwtAuthenticationResponse;
import kg.megalab.jwt_demo_service.dto.SignUpRequest;
import kg.megalab.jwt_demo_service.enums.UserRole;
import kg.megalab.jwt_demo_service.model.User;
import kg.megalab.jwt_demo_service.service.AuthenticationService;
import kg.megalab.jwt_demo_service.service.JwtService;
import kg.megalab.jwt_demo_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {


    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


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

    @Override
    public JwtAuthenticationResponse signIn(SignUpRequest signUpRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                signUpRequest.getUsername(),
                signUpRequest.getPassword()
        ));

        var user = userService
                .userDetailsService()
                .loadUserByUsername(signUpRequest.getUsername());

        var jwt = jwtService.generateToken(user);
        return new JwtAuthenticationResponse(jwt);
    }
}
