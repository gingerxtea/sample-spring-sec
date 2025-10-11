package me.yasssu.spring.secpractice.service;

import me.yasssu.spring.secpractice.dto.SignUpRequest;
import me.yasssu.spring.secpractice.entity.User;
import me.yasssu.spring.secpractice.exception.AccountAlreadyExistsException;
import me.yasssu.spring.secpractice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    public final String ERROR_MESSAGE = "Account already exists with the email '%s'. Please verify";
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void signup(SignUpRequest signUpRequest){
        String email = signUpRequest.getEmail();
        Optional<User> userOptional = userRepository.findByEmail(email);

        userOptional.ifPresent(user -> {
            throw new AccountAlreadyExistsException(String.format(ERROR_MESSAGE, user.getEmail()));
        });

        String encodedPassword = passwordEncoder.encode(signUpRequest.getPassword());
        User newUser = userRepository.save(new User(signUpRequest.getName(), signUpRequest.getEmail(), encodedPassword));
    }
}
