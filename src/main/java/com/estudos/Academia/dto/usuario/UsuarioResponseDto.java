package com.estudos.Academia.dto.usuario;

import com.estudos.Academia.enums.perfil.Perfil;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioResponseDto {

    private Long id;
    private String email;
    private Perfil perfil;
}
