package com.deliveryX.usuarioService.controller;

import com.deliveryX.usuarioService.dto.*;
import com.deliveryX.usuarioService.model.Entregador;
import com.deliveryX.usuarioService.service.EntregadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entregador")
@RequiredArgsConstructor
public class EntregadorController {

    private final EntregadorService entregadorService;

    @PostMapping("/cadastro")
    public CadastroResponseDTO cadastrarEntregador(@Valid @RequestBody EntregadorRequestDTO entregadorRequest) {
        return entregadorService.cadastrarEntregador(entregadorRequest);
    }

    @PostMapping("/login")
    public LoginResponseDTO loginEntregador(@Valid @RequestBody LoginRequestDTO loginRequest) {
        return entregadorService.loginEntregador(loginRequest);
    }

    @GetMapping
    public PerfilEntregadorResponseDTO buscarEntregador(@AuthenticationPrincipal Entregador entregador) {
        return entregadorService.buscarEntregador(entregador);
    }

    @DeleteMapping
    public void deletarEntregador(@AuthenticationPrincipal Entregador entregador) {
        entregadorService.deletarEntregador(entregador);
    }
}
