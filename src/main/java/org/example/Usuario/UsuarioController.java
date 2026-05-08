package org.example.Usuario;

import jakarta.validation.Valid;
import org.example.Vuelo.NewIdDTO;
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
    public ResponseEntity<NewIdDTO> register(@Valid @RequestBody RegisterUserDTO newUser) {
        usuariosEnMemoria.add(newUser);
        return ResponseEntity.ok(new NewIdDTO(contadorId++));
    }
}

