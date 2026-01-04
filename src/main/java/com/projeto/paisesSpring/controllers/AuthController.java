package com.projeto.paisesSpring.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projeto.paisesSpring.infra.DadosToken;
import com.projeto.paisesSpring.infra.TokenService;
import com.projeto.paisesSpring.users.DadosAuth;
import com.projeto.paisesSpring.users.User;

import jakarta.validation.Valid;

@RestController
@RequestMapping("login")
public class AuthController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<?> login( @RequestBody @Valid DadosAuth dados)
    {
        var token = new UsernamePasswordAuthenticationToken(dados.login(),dados.senha());
        var auth = manager.authenticate(token);
        var tokenJWT = tokenService.token((User) auth.getPrincipal());
        return ResponseEntity.ok(new DadosToken(tokenJWT));
    }

}
