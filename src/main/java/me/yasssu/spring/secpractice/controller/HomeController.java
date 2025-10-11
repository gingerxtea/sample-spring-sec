package me.yasssu.spring.secpractice.controller;

import jakarta.validation.Valid;
import me.yasssu.spring.secpractice.dto.LoginRequest;
import me.yasssu.spring.secpractice.dto.SignUpRequest;
import me.yasssu.spring.secpractice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api")
public class HomeController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    public HomeController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }

    @GetMapping("/home")
    public ResponseEntity<String> greetings(){
        return ResponseEntity.ok("<h1>Hello!!!</h1>");
    }

    @PostMapping(path = "/signup")
    public ResponseEntity<Void> signUpMethod(@Valid @RequestBody SignUpRequest signUpRequest, Integer a){
        userService.signup(signUpRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping(path = "/login")
    public ResponseEntity<Void> loginMethod(@Valid @RequestBody LoginRequest loginRequest){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok().build();
    }

}
