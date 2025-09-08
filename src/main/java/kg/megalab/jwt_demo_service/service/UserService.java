package kg.megalab.jwt_demo_service.service;

import kg.megalab.jwt_demo_service.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService {
    void save(User user);

    UserDetailsService userDetailsService();
}
