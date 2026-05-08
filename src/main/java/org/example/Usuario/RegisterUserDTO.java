package org.example.Usuario;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterUserDTO {
    private Long id;
    public Long getId() {
        return id;
    }

    @NotBlank(message = "El email es requerido")
    @Email(message = "Debe ser un email válido")
    private String email;

    @NotBlank(message = "El nombre es requerido")
    // Al menos una mayúscula (A-Z)
    @Pattern(regexp = ".*[A-Z].*", message = "El nombre debe contener al menos una letra mayúscula")
    private String firstName;

    @NotBlank(message = "El apellido es requerido")
    @Pattern(regexp = ".*[A-Z].*", message = "El apellido debe contener al menos una letra mayúscula")
    private String lastName;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    // Al menos una letra (?=.*[a-zA-Z]) y un número (?=.*\\d)
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).+$",
            message = "La contraseña debe tener al menos una letra y un número")
    private String password;
}
