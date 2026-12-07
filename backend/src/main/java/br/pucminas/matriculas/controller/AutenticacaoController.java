package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.LoginRequest;
import br.pucminas.matriculas.dto.LoginResponse;
import br.pucminas.matriculas.dto.UsuarioLogadoResponse;
import br.pucminas.matriculas.service.AutenticacaoService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AutenticacaoController {

    private final AutenticacaoService autenticacaoService;

    public AutenticacaoController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return autenticacaoService.login(request.login(), request.senha());
    }

    /** Retorna os dados do usuário dono do token enviado no header Authorization. */
    @GetMapping("/me")
    public UsuarioLogadoResponse usuarioLogado(@AuthenticationPrincipal Jwt jwt) {
        return new UsuarioLogadoResponse(
                jwt.getClaimAsString("id"),
                jwt.getClaimAsString("nome"),
                jwt.getSubject(),
                jwt.getClaimAsString("perfil"));
    }
}
