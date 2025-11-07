package com.deliveryX.usuarioService.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO (@NotBlank(message = "O campo cpf é obrigatorio!") String cpf,
                               @NotBlank(message = "O campo senha é obrigatorio!") String senha){
}
