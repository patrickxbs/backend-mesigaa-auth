package com.mesigaa.userauth.service;

import com.mesigaa.userauth.domain.Usuario;
import com.mesigaa.userauth.dto.UsuarioRequestDto;
import com.mesigaa.userauth.dto.UsuarioResponseDto;
import com.mesigaa.userauth.exception.BadRequestException;
import com.mesigaa.userauth.mapper.UsuarioMapper;
import com.mesigaa.userauth.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    public UsuarioResponseDto criar(UsuarioRequestDto request) {

        if (usuarioRepository.findByMatricula(request.matricula()) != null)
            throw new BadRequestException("Matricula já cadastrada no sistema");

        if (usuarioRepository.findByEmail(request.email()) != null)
            throw new BadRequestException("Usuario já cadastrado");

        if (!request.senha().equals(request.confirmarSenha()))
            throw new BadRequestException("Confirmação de senha incorreta.");

        Usuario usuario = usuarioMapper.toUsuario(request);
        usuario.setSenha(passwordEncoder.encode(usuario.getPassword()));

        return usuarioMapper.toDto(usuarioRepository.save(usuario));
    }
}
