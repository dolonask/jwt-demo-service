package kg.megalab.jwt_demo_service.controller;

import jakarta.validation.Valid;
import kg.megalab.jwt_demo_service.dto.JwtAuthenticationResponse;
import kg.megalab.jwt_demo_service.dto.SignUpRequest;
import kg.megalab.jwt_demo_service.service.AuthenticationService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/sign-up")
    public JwtAuthenticationResponse signUp(@RequestBody SignUpRequest signUpRequest){
        return authenticationService.singUp(signUpRequest);
    }

    @PostMapping("/sign-in")
    public JwtAuthenticationResponse signIn(@Valid @RequestBody SignUpRequest signUpRequest){
        return authenticationService.signIn(signUpRequest);
    }
}
