package kg.megalab.jwt_demo_service.service.impl;

import kg.megalab.jwt_demo_service.model.User;
import kg.megalab.jwt_demo_service.repository.UserRepo;
import kg.megalab.jwt_demo_service.service.UserService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public void save(User user) {
        userRepo.save(user);
    }

    @Override
    public UserDetailsService userDetailsService() {

        return this::getByUsername;

    }


    public User getByUsername(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));

    }




}
