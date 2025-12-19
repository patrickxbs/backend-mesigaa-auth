package com.mesigaa.userauth.controller;

import com.mesigaa.userauth.dto.UsuarioRequestDto;
import com.mesigaa.userauth.dto.UsuarioResponseDto;
import com.mesigaa.userauth.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "registro", description = "Cria um novo usuario")
@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping("/registro")
    @Operation(summary = "Cria um novo usuario",
            description = "Ao criar um usuário, poderá fazer a autenticação")
    public ResponseEntity<UsuarioResponseDto> registro(@RequestBody @Valid UsuarioRequestDto usuarioRequestDto) {
        UsuarioResponseDto response = usuarioService.criar(usuarioRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
