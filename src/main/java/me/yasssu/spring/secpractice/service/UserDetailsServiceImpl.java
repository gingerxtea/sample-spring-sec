package me.yasssu.spring.secpractice.service;

import me.yasssu.spring.secpractice.entity.User;
import me.yasssu.spring.secpractice.exception.UserNotFoundException;
import me.yasssu.spring.secpractice.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if(username == null) return null;
        User userOptional = userRepository.findByEmail(username).orElseThrow(
                () -> new UserNotFoundException(String.format("user not found wit given email '%s'",username))
        );
        return org.springframework.security.core.userdetails.User.builder()
                .username(userOptional.getName())
                .password(userOptional.getPassword())
                .build();
    }
}
