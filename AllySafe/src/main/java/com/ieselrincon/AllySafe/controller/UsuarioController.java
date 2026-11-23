package com.ieselrincon.AllySafe.controller;

import com.ieselrincon.AllySafe.dto.AuthResponse;
import com.ieselrincon.AllySafe.dto.LoginRequest;
import com.ieselrincon.AllySafe.model.Usuario;
import com.ieselrincon.AllySafe.security.JwtService;
import com.ieselrincon.AllySafe.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;

    public UsuarioController(UsuarioService usuarioService, JwtService jwtService) {
        this.usuarioService = usuarioService;
        this.jwtService = jwtService;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@Valid @RequestBody Usuario usuario) {
        Usuario nuevoUsuario = usuarioService.guardar(usuario);
        String token = jwtService.generarToken(nuevoUsuario.getCorreo());
        AuthResponse response = new AuthResponse(
                token,
                nuevoUsuario.getIdUsuario(),
                nuevoUsuario.getNombre(),
                nuevoUsuario.getCorreo()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        Optional<Usuario> usuarioOpt = usuarioService.login(loginRequest.getCorreo(), loginRequest.getContrasena());
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            String token = jwtService.generarToken(usuario.getCorreo());
            AuthResponse response = new AuthResponse(
                    token,
                    usuario.getIdUsuario(),
                    usuario.getNombre(),
                    usuario.getCorreo()
            );
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Correo o contraseña incorrectos.");
    }
}