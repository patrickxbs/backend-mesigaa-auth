package com.mesigaa.userauth.mapper;

import com.mesigaa.userauth.domain.Usuario;
import com.mesigaa.userauth.dto.UsuarioRequestDto;
import com.mesigaa.userauth.dto.UsuarioResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UsuarioMapper  {

    Usuario toUsuario(UsuarioRequestDto usuarioRequestDto);

    UsuarioResponseDto toDto(Usuario usuario);
}
