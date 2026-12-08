package com.estudos.Academia.dto.auth;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LoginResponseDto {

    private String accessToken;
    private String tokenType;

}
