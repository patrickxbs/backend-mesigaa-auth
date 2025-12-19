package com.mesigaa.userauth.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDto(@NotBlank String nome,
                                @NotBlank String matricula,
                                @NotBlank String email,
                                @NotBlank String curso,
                                @NotBlank String ingresso,
                                @NotBlank String senha,
                                @NotBlank String confirmarSenha) {
}
