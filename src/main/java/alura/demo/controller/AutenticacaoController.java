package alura.demo.controller;


import alura.demo.config.DadosAutenticacao;
import alura.demo.config.DadosTokenJWT;
import alura.demo.config.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<DadosTokenJWT> login(
            @RequestBody @Valid DadosAutenticacao dados
    ) {
        try {
            var authenticationToken =
                    new UsernamePasswordAuthenticationToken(
                            dados.login(),
                            dados.senha()
                    );

            var authentication = manager.authenticate(authenticationToken);

            var tokenJWT = tokenService.gerarToken(authentication.getName());

            return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).build();
        }
    }
}
