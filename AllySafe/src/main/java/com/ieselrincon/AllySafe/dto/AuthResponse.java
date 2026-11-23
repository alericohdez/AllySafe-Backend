package com.ieselrincon.AllySafe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private Integer idUsuario;
    private String nombre;
    private String correo;
}