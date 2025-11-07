package com.deliveryX.usuarioService.service;

import com.deliveryX.usuarioService.config.security.TokenService;
import com.deliveryX.usuarioService.dto.*;
import com.deliveryX.usuarioService.model.Entregador;
import com.deliveryX.usuarioService.repository.EntregadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EntregadorService {

    private final EntregadorRepository entregadorRepository;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public CadastroResponseDTO cadastrarEntregador(EntregadorRequestDTO entregadorRequest) {

        Entregador novoEntregador = new Entregador();
        novoEntregador.setNome(entregadorRequest.nome());
        novoEntregador.setCpf(entregadorRequest.cpf());

        String senhaCriptografada = new BCryptPasswordEncoder().encode(entregadorRequest.senha());
        novoEntregador.setSenha(senhaCriptografada);

        entregadorRepository.save(novoEntregador);

        return new CadastroResponseDTO(
                novoEntregador.getNome()
        );
    }

    public LoginResponseDTO loginEntregador(LoginRequestDTO loginRequest) {

        var nomeSenhaEntregador = new UsernamePasswordAuthenticationToken(loginRequest.cpf(), loginRequest.senha());
        var auth = this.authenticationManager.authenticate(nomeSenhaEntregador);

        var token = tokenService.generateToken((Entregador) auth.getPrincipal());

        return new LoginResponseDTO(token);
    }

    public PerfilEntregadorResponseDTO buscarEntregador(Entregador entregador) {
        return new PerfilEntregadorResponseDTO(
                entregador.getNome(),
                entregador.getCpf()
        );
    }

    public void deletarEntregador(Entregador entregador) {
        entregadorRepository.delete(entregador);
    }
}
