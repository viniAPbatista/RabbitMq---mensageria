package com.deliveryX.usuarioService.service;

import com.deliveryX.usuarioService.config.mensageria.NovoUsuarioPayload;
import com.deliveryX.usuarioService.config.mensageria.Producer;
import com.deliveryX.usuarioService.config.security.TokenService;
import com.deliveryX.usuarioService.dto.*;
import com.deliveryX.usuarioService.model.Cliente;
import com.deliveryX.usuarioService.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final Producer producer;

    public CadastroResponseDTO cadastrarCliente(ClienteRequestDTO clienteRequest) {

        Cliente novoCliente = new Cliente();
        novoCliente.setNome(clienteRequest.nome());
        novoCliente.setCpf(clienteRequest.cpf());
        novoCliente.setTelefone(clienteRequest.telefone());
        novoCliente.setEndereco(clienteRequest.endereco());

        String senhaCriptografada = new BCryptPasswordEncoder().encode(clienteRequest.senha());
        novoCliente.setSenha(senhaCriptografada);

        clienteRepository.save(novoCliente);

        NovoUsuarioPayload clienteMensagem = new NovoUsuarioPayload(
                novoCliente.getId_cliente(),
                novoCliente.getNome(),
                novoCliente.getEndereco()
        );

        producer.sendMessage(clienteMensagem);

        return toResponse(novoCliente);
    }

    public LoginResponseDTO loginCliente(LoginRequestDTO loginRequest) {

        var nomeSenhaCliente = new UsernamePasswordAuthenticationToken(loginRequest.cpf(), loginRequest.senha());
        var auth = this.authenticationManager.authenticate(nomeSenhaCliente);

        var token = tokenService.generateToken((Cliente) auth.getPrincipal());

        return new LoginResponseDTO(token);
    }

    public PerfilResponseDTO buscarCliente(Cliente cliente) {
        return new PerfilResponseDTO(
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getTelefone(),
                cliente.getEndereco()
        );
    }

    public PerfilResponseDTO atualzarPerfilCliente(Cliente cliente, AtualizarPerfilRequestDTO atualizarRequest) {

        if(atualizarRequest.telefone() != null && !atualizarRequest.telefone().isBlank()) {
            cliente.setTelefone(atualizarRequest.telefone());
        }

        if(atualizarRequest.endereco() != null && !atualizarRequest.endereco().isBlank()) {
            cliente.setEndereco(atualizarRequest.endereco());
        }

        if(atualizarRequest.senha() != null && !atualizarRequest.senha().isBlank()) {
            String senhaCriptografada = new BCryptPasswordEncoder().encode(atualizarRequest.senha());
            cliente.setSenha(senhaCriptografada);
        }

        clienteRepository.save(cliente);

        return new PerfilResponseDTO(
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getTelefone(),
                cliente.getEndereco()
        );
    }

    public void deletarCliente(Cliente cliente) {
        clienteRepository.delete(cliente);
    }

    private CadastroResponseDTO toResponse(Cliente cliente) {

        return new CadastroResponseDTO(
                cliente.getNome()
        );
    }
}
