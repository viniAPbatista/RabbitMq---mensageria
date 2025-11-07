package com.deliveryX.usuarioService.config.mensageria;

import java.util.UUID;

public record NovoUsuarioPayload(UUID id,
                                 String nome,
                                 String endereco) {
}
