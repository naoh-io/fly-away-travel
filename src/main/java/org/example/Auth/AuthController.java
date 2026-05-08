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

        // 1. Buscar si el email existe en tu lista de UserController
        // (Asumiendo que usuariosEnMemoria es estática y accesible)
        var usuarioOpt = UsuarioController.usuariosEnMemoria.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(loginRequest.getEmail()))
                .findFirst();

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email desconocido");
        }
        RegisterUserDTO usuario = usuarioOpt.get();

        // 3. Validar contraseña incorrecta
        if (!usuario.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Contraseña incorrecta");
        }

        // 4. Retornar token JWT (simulado por ahora para cumplir con el formato)
        String fakeJwt = "<eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.simulated.token>" + usuario.getFirstName();
        return ResponseEntity.ok(Map.of("token", fakeJwt));
    }
}
