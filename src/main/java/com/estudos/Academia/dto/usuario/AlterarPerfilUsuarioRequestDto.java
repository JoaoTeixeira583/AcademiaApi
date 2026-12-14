package com.estudos.Academia.dto.usuario;

import com.estudos.Academia.enums.perfil.Perfil;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlterarPerfilUsuarioRequestDto {

    @NotNull
    private Perfil perfil;
}
