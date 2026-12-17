package ru.skypro.homework.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Register {

    @Size(min = 4, max = 32)
    private String username;

    @Size(min = 8, max = 16)
    private String password;
    /**
     * Расхождения на стороне инструкции openapi.yaml
     * <p> Минимальный размер данного поля в {@link ru.skypro.homework.dto.UpdateUser} равен 3
     */
    @Size(min = 2, max = 16)
    private String firstName;
    /**
     * Расхождения на стороне инструкции openapi.yaml
     * <p> Минимальный размер данного поля в {@link ru.skypro.homework.dto.UpdateUser} равен 3
     */
    @Size(min = 2, max = 16)
    private String lastName;

    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    private String phone;

    private Role role;

}
