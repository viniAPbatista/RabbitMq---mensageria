package com.deliveryX.usuarioService.config.security;

import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioAutenticavel extends UserDetails {
    String getCpf();
}
