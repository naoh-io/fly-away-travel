package org.example.Usuario;

import jakarta.validation.Valid;
import org.example.Vuelo.NewIdDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UsuarioController {

    //lista temporal para guardar usuarios
    public static final List<RegisterUserDTO> usuariosEnMemoria = new ArrayList<>();
    private static long contadorId = 1;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterUserDTO newUser) {
        boolean emailExiste = usuariosEnMemoria.stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(newUser.getEmail()));

        if (emailExiste) {
            return ResponseEntity.badRequest().body("El email ya está registrado");
        }

        newUser.setId(contadorId++);
        usuariosEnMemoria.add(newUser);

        NewIdDTO response = new NewIdDTO(newUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @DeleteMapping("/clear")
    public ResponseEntity<?> clear() {
        usuariosEnMemoria.clear();
        contadorId = 1L;
        return ResponseEntity.ok().build();
    }
}

