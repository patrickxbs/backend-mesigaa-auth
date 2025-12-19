package com.mesigaa.userauth.dto;

public record UsuarioResponseDto(Long id,
                                 String nome,
                                 String matricula,
                                 String email,
                                 String curso,
                                 String ingresso) {
}
