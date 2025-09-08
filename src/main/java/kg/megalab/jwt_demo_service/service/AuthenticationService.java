package kg.megalab.jwt_demo_service.service;

import kg.megalab.jwt_demo_service.dto.JwtAuthenticationResponse;
import kg.megalab.jwt_demo_service.dto.SignUpRequest;

public interface AuthenticationService {

    JwtAuthenticationResponse singUp(SignUpRequest signUpRequest);
}
