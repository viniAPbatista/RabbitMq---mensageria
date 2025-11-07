package com.deliveryX.usuarioService.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(@NotBlank(message = "O campo nome é obrigatorio!") String nome,
                                @NotBlank(message = "O campo cpf é obrigatorio!") String cpf,
                                @NotBlank(message = "O campo telefone é obrigatorio!") String telefone,
                                @NotBlank(message = "O campo endereco é obrigatorio!") String endereco,
                                @NotBlank(message = "O campo senha é obrigatorio!") String senha) {
}
