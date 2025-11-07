package com.deliveryX.usuarioService.config.security;

import com.deliveryX.usuarioService.repository.ClienteRepository;
import com.deliveryX.usuarioService.repository.EntregadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorizationService implements UserDetailsService {

    private final ClienteRepository clienteRepository;
    private final EntregadorRepository entregadorRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return clienteRepository.findByCpf(username)
                .map(c -> (UserDetails) c)
                .orElseGet(() ->
                    entregadorRepository.findByCpf(username)
                            .map(e -> (UserDetails) e)
                            .orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado!"))
                );
    }
}
