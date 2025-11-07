package com.deliveryX.usuarioService.controller;

import com.deliveryX.usuarioService.dto.*;
import com.deliveryX.usuarioService.model.Cliente;
import com.deliveryX.usuarioService.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping("/cadastro")
    public CadastroResponseDTO cadastrarCliente(@RequestBody @Valid ClienteRequestDTO clienteRequest) {
        return clienteService.cadastrarCliente(clienteRequest);
    }

    @PostMapping("/login")
    public LoginResponseDTO loginCliente(@RequestBody @Valid LoginRequestDTO loginRequest) {
        return clienteService.loginCliente(loginRequest);
    }

    @GetMapping
    public PerfilResponseDTO buscarCliente(@AuthenticationPrincipal Cliente cliente) {
        return clienteService.buscarCliente(cliente);
    }

    @PatchMapping
    public PerfilResponseDTO atualizarPerfilCliente(@AuthenticationPrincipal Cliente cliente, @RequestBody @Valid AtualizarPerfilRequestDTO atualizarRequest) {
        return clienteService.atualzarPerfilCliente(cliente, atualizarRequest);
    }

    @DeleteMapping
    public void deletarCliente(@AuthenticationPrincipal Cliente cliente) {
        clienteService.deletarCliente(cliente);
    }
}
