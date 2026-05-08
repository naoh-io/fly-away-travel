package org.example.Auth;

import jakarta.validation.Valid;
import org.example.Usuario.LoginRequestDTO;
import org.example.Usuario.RegisterUserDTO;
import org.example.Usuario.TokenResponseDTO;
import org.example.Usuario.UsuarioController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequest) {

        var usuarioOpt = UsuarioController.usuariosEnMemoria.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(loginRequest.getEmail()))
                .findFirst();

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email desconocido");
        }

        RegisterUserDTO usuario = usuarioOpt.get();


        if (!usuario.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Contraseña incorrecta");
        }


        String simulatedJwt = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c";
        return ResponseEntity.ok(Map.of("token", simulatedJwt));
    }
}
